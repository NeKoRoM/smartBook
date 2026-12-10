package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.PlainTooltipTokens;
import androidx.compose.material3.tokens.RichTooltipTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpSize;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ao\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0093\u0001\u0010\u0018\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001aH\u0010$\u001a\u00020#*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m150671d2 = {"Landroidx/compose/material3/TooltipScope;", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/DpSize;", "caretSize", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "contentColor", "containerColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "shadowElevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "title", "action", "Landroidx/compose/material3/RichTooltipColors;", "colors", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/material3/CaretType;", "caretType", "Landroidx/compose/ui/unit/Density;", "density", "Landroid/content/res/Configuration;", "configuration", "Landroidx/compose/ui/layout/LayoutCoordinates;", "anchorLayoutCoordinates", "Landroidx/compose/ui/draw/DrawResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Tooltip_androidKt {
    /* JADX WARN: Code duplicated, block: B:105:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:123:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0166  */
    /* JADX WARN: Code duplicated, block: B:125:0x0169  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x018d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:159:0x021c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0222  */
    /* JADX WARN: Code duplicated, block: B:167:0x0235  */
    /* JADX WARN: Code duplicated, block: B:169:0x023b  */
    /* JADX WARN: Code duplicated, block: B:175:0x024c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0254  */
    /* JADX WARN: Code duplicated, block: B:179:0x0271  */
    /* JADX WARN: Code duplicated, block: B:182:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x010a  */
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
    /* JADX INFO: renamed from: a */
    public static final void m13402a(final TooltipScope tooltipScope, Modifier modifier, long j3, Shape shape, long j4, long j5, float f3, float f4, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shape2;
        final long jM13369d;
        long j6;
        int i6;
        float f5;
        int i7;
        int i8;
        float f6;
        int i9;
        int i10;
        Modifier modifier2;
        long jM23590a;
        Shape shapeM13368c;
        long jM13367b;
        float fM23553h;
        float fM23553h2;
        float f7;
        long j7;
        final long j8;
        boolean z2;
        Modifier modifierMo2732j0;
        float f8;
        long j9;
        Modifier modifier3;
        final Density density;
        final Configuration configuration;
        boolean zMo14935p;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        int i13;
        Composer composerMo14944y = composer.mo14944y(1407069716);
        if ((Integer.MIN_VALUE & i4) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(tooltipScope) : composerMo14944y.mo14911N(tooltipScope) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i14 = i4 & 1;
        if (i14 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                if ((i4 & 2) == 0 || !composerMo14944y.mo14941v(j3)) {
                    i13 = 128;
                } else {
                    i13 = 256;
                }
                i5 |= i13;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 4) == 0) {
                    shape2 = shape;
                    int i15 = composerMo14944y.mo14935p(shape2) ? C13781a.f101803n : 1024;
                    i5 |= i15;
                } else {
                    shape2 = shape;
                }
                i5 |= i15;
            } else {
                shape2 = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 8) == 0) {
                    jM13369d = j4;
                    if (composerMo14944y.mo14941v(jM13369d)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    jM13369d = j4;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                jM13369d = j4;
            }
            if ((i3 & 196608) == 0) {
                j6 = j5;
                if ((i4 & 16) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i11 = 65536;
                } else {
                    i11 = 131072;
                }
                i5 |= i11;
            } else {
                j6 = j5;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 1572864;
                f5 = f3;
            } else {
                f5 = f3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f5)) {
                        i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i7 = 524288;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 12582912;
                f6 = f4;
            } else {
                f6 = f4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f6)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i5 |= i9;
                }
            }
            if ((i4 & 128) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i5 |= i10;
            }
            if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 2) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -897;
                    } else {
                        jM23590a = j3;
                    }
                    if ((i4 & 4) != 0) {
                        shapeM13368c = TooltipDefaults.f21825a.m13368c(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM13368c = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        jM13369d = TooltipDefaults.f21825a.m13369d(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 16) != 0) {
                        jM13367b = TooltipDefaults.f21825a.m13367b(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM13367b = j6;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f5;
                    }
                    if (i8 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f6;
                    }
                    long j10 = jM13367b;
                    shape2 = shapeM13368c;
                    f7 = fM23553h;
                    j7 = jM23590a;
                    j8 = j10;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -7169;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -57345;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -458753;
                    }
                    modifier2 = modifier;
                    f7 = f5;
                    fM23553h2 = f6;
                    i5 = i5;
                    j8 = j6;
                    j7 = j3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1407069716, i5, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:73)");
                }
                composerMo14944y.mo14936q(-333850415);
                if (j7 != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | ((((i5 & 458752) ^ 196608) <= 131072 && composerMo14944y.mo14941v(j8)) || (i5 & 196608) == 131072) | ((((i5 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(j7)) || (i5 & 384) == 256);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        final long j11 = j8;
                        final long j12 = j7;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Plain, density, configuration, j11, j12, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                jM13369d = jM13369d;
                int i16 = i5 >> 6;
                SurfaceKt.m12940a(modifierMo2732j0, shape2, j8, 0L, f7, fM23553h2, null, ComposableLambdaKt.m16516e(1430116975, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13406b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1430116975, i17, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:97)");
                        }
                        Modifier modifierM5390h = PaddingKt.m5390h(SizeKt.m5478x(Modifier.INSTANCE, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13379g(), 0.0f, 8, null), TooltipKt.m13378f());
                        long j13 = jM13369d;
                        Function2 function3 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(j13)), TextKt.m13182f().m15383d(TypographyKt.m13460c(PlainTooltipTokens.f23976a.m14546d(), composer2, 6))}, function3, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13406b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | ((i5 >> 9) & 896) | (57344 & i16) | (i16 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f8 = f7;
                shape2 = shape2;
                j9 = j7;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier;
                j9 = j3;
                f8 = f5;
                fM23553h2 = f6;
                j8 = j6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j13 = j9;
                final Shape shape3 = shape2;
                final long j14 = jM13369d;
                final float f9 = f8;
                final float f10 = fM23553h2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13407b(Composer composer2, int i17) {
                        Tooltip_androidKt.m13402a(tooltipScope, modifier4, j13, shape3, j14, j8, f9, f10, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13407b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) != 0) {
            if ((i4 & 2) == 0) {
                i13 = 128;
            } else {
                i13 = 128;
            }
            i5 |= i13;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 4) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i15;
            } else {
                shape2 = shape;
            }
            i5 |= i15;
        } else {
            shape2 = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 8) == 0) {
                jM13369d = j4;
                if (composerMo14944y.mo14941v(jM13369d)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                jM13369d = j4;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            jM13369d = j4;
        }
        if ((i3 & 196608) == 0) {
            j6 = j5;
            if ((i4 & 16) == 0) {
                i11 = 65536;
            } else {
                i11 = 65536;
            }
            i5 |= i11;
        } else {
            j6 = j5;
        }
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 1572864;
            f5 = f3;
        } else {
            f5 = f3;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f5)) {
                    i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 12582912;
            f6 = f4;
        } else {
            f6 = f4;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f6)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
        }
        if ((i4 & 128) != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i5 |= i10;
        }
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -897;
                } else {
                    jM23590a = j3;
                }
                if ((i4 & 4) != 0) {
                    shapeM13368c = TooltipDefaults.f21825a.m13368c(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM13368c = shape2;
                }
                if ((i4 & 8) != 0) {
                    jM13369d = TooltipDefaults.f21825a.m13369d(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 16) != 0) {
                    jM13367b = TooltipDefaults.f21825a.m13367b(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM13367b = j6;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f5;
                }
                if (i8 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f6;
                }
                long j15 = jM13367b;
                shape2 = shapeM13368c;
                f7 = fM23553h;
                j7 = jM23590a;
                j8 = j15;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -897;
                } else {
                    jM23590a = j3;
                }
                if ((i4 & 4) != 0) {
                    shapeM13368c = TooltipDefaults.f21825a.m13368c(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM13368c = shape2;
                }
                if ((i4 & 8) != 0) {
                    jM13369d = TooltipDefaults.f21825a.m13369d(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 16) != 0) {
                    jM13367b = TooltipDefaults.f21825a.m13367b(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM13367b = j6;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f5;
                }
                if (i8 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f6;
                }
                long j16 = jM13367b;
                shape2 = shapeM13368c;
                f7 = fM23553h;
                j7 = jM23590a;
                j8 = j16;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1407069716, i5, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:73)");
            }
            composerMo14944y.mo14936q(-333850415);
            if (j7 != 9205357640488583168L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | ((((i5 & 458752) ^ 196608) <= 131072 && composerMo14944y.mo14941v(j8)) || (i5 & 196608) == 131072) | ((((i5 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(j7)) || (i5 & 384) == 256);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final long j17 = j8;
                    final long j18 = j7;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Plain, density, configuration, j17, j18, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final long j19 = j8;
                    final long j110 = j7;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Plain, density, configuration, j19, j110, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierMo2732j0 = tooltipScope.mo13397a(companion2, (Function2) objMo14909L).mo2732j0(modifier2);
            } else {
                modifierMo2732j0 = modifier2;
            }
            composerMo14944y.mo14933n();
            jM13369d = jM13369d;
            int i17 = i5 >> 6;
            SurfaceKt.m12940a(modifierMo2732j0, shape2, j8, 0L, f7, fM23553h2, null, ComposableLambdaKt.m16516e(1430116975, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13406b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1430116975, i18, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:97)");
                    }
                    Modifier modifierM5390h = PaddingKt.m5390h(SizeKt.m5478x(Modifier.INSTANCE, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13379g(), 0.0f, 8, null), TooltipKt.m13378f());
                    long j111 = jM13369d;
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(j111)), TextKt.m13182f().m15383d(TypographyKt.m13460c(PlainTooltipTokens.f23976a.m14546d(), composer2, 6))}, function3, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13406b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | ((i5 >> 9) & 896) | (57344 & i17) | (i17 & 458752), 72);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f8 = f7;
            shape2 = shape2;
            j9 = j7;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -897;
                } else {
                    jM23590a = j3;
                }
                if ((i4 & 4) != 0) {
                    shapeM13368c = TooltipDefaults.f21825a.m13368c(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM13368c = shape2;
                }
                if ((i4 & 8) != 0) {
                    jM13369d = TooltipDefaults.f21825a.m13369d(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 16) != 0) {
                    jM13367b = TooltipDefaults.f21825a.m13367b(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM13367b = j6;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f5;
                }
                if (i8 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f6;
                }
                long j111 = jM13367b;
                shape2 = shapeM13368c;
                f7 = fM23553h;
                j7 = jM23590a;
                j8 = j111;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 2) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -897;
                } else {
                    jM23590a = j3;
                }
                if ((i4 & 4) != 0) {
                    shapeM13368c = TooltipDefaults.f21825a.m13368c(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM13368c = shape2;
                }
                if ((i4 & 8) != 0) {
                    jM13369d = TooltipDefaults.f21825a.m13369d(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 16) != 0) {
                    jM13367b = TooltipDefaults.f21825a.m13367b(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM13367b = j6;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f5;
                }
                if (i8 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f6;
                }
                long j112 = jM13367b;
                shape2 = shapeM13368c;
                f7 = fM23553h;
                j7 = jM23590a;
                j8 = j112;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1407069716, i5, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:73)");
            }
            composerMo14944y.mo14936q(-333850415);
            if (j7 != 9205357640488583168L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                Modifier.Companion companion3 = Modifier.INSTANCE;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | ((((i5 & 458752) ^ 196608) <= 131072 && composerMo14944y.mo14941v(j8)) || (i5 & 196608) == 131072) | ((((i5 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(j7)) || (i5 & 384) == 256);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final long j113 = j8;
                    final long j114 = j7;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Plain, density, configuration, j113, j114, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final long j115 = j8;
                    final long j116 = j7;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Plain, density, configuration, j115, j116, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierMo2732j0 = tooltipScope.mo13397a(companion3, (Function2) objMo14909L).mo2732j0(modifier2);
            } else {
                modifierMo2732j0 = modifier2;
            }
            composerMo14944y.mo14933n();
            jM13369d = jM13369d;
            int i18 = i5 >> 6;
            SurfaceKt.m12940a(modifierMo2732j0, shape2, j8, 0L, f7, fM23553h2, null, ComposableLambdaKt.m16516e(1430116975, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13406b(Composer composer2, int i19) {
                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1430116975, i19, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:97)");
                    }
                    Modifier modifierM5390h = PaddingKt.m5390h(SizeKt.m5478x(Modifier.INSTANCE, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13379g(), 0.0f, 8, null), TooltipKt.m13378f());
                    long j117 = jM13369d;
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion4.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                    Function2 function2M19970b = companion4.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(j117)), TextKt.m13182f().m15383d(TypographyKt.m13460c(PlainTooltipTokens.f23976a.m14546d(), composer2, 6))}, function3, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13406b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | ((i5 >> 9) & 896) | (57344 & i18) | (i18 & 458752), 72);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f8 = f7;
            shape2 = shape2;
            j9 = j7;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j117 = j9;
            final Shape shape4 = shape2;
            final long j118 = jM13369d;
            final float f11 = f8;
            final float f12 = fM23553h2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13407b(Composer composer2, int i19) {
                    Tooltip_androidKt.m13402a(tooltipScope, modifier5, j117, shape4, j118, j8, f11, f12, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13407b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0117  */
    /* JADX WARN: Code duplicated, block: B:103:0x011a  */
    /* JADX WARN: Code duplicated, block: B:105:0x011e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0124  */
    /* JADX WARN: Code duplicated, block: B:108:0x0127  */
    /* JADX WARN: Code duplicated, block: B:112:0x0133  */
    /* JADX WARN: Code duplicated, block: B:116:0x014b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0159  */
    /* JADX WARN: Code duplicated, block: B:131:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0188  */
    /* JADX WARN: Code duplicated, block: B:133:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x0192  */
    /* JADX WARN: Code duplicated, block: B:140:0x0197  */
    /* JADX WARN: Code duplicated, block: B:143:0x019c  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x022e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0230  */
    /* JADX WARN: Code duplicated, block: B:167:0x0233  */
    /* JADX WARN: Code duplicated, block: B:169:0x026a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0270  */
    /* JADX WARN: Code duplicated, block: B:177:0x027f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0287  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:184:0x030f  */
    /* JADX WARN: Code duplicated, block: B:188:0x031f  */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x010d  */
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
    /* JADX INFO: renamed from: b */
    public static final void m13403b(final TooltipScope tooltipScope, Modifier modifier, Function2 function2, Function2 function3, long j3, Shape shape, RichTooltipColors richTooltipColors, float f3, float f4, final Function2 function4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Function2 function5;
        int i9;
        long j4;
        Shape shapeM13370e;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        final Function2 function6;
        Function2 function7;
        long jM23590a;
        RichTooltipColors richTooltipColorsM13372g;
        float fM14164a;
        float fM14569d;
        final RichTooltipColors richTooltipColors2;
        int i15;
        float f5;
        final long jM11245a;
        boolean z2;
        Modifier modifierMo2732j0;
        final Function2 function8;
        final Function2 function9;
        final long j5;
        final float f6;
        final RichTooltipColors richTooltipColors3;
        final Density density;
        final Configuration configuration;
        boolean zMo14935p;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        int i17;
        Composer composerMo14944y = composer.mo14944y(1867454921);
        if ((Integer.MIN_VALUE & i4) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(tooltipScope) : composerMo14944y.mo14911N(tooltipScope) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i18 = i4 & 1;
        if (i18 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 2;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 4;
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
                    if ((i3 & 24576) == 0) {
                        j4 = j3;
                        if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i17 = Segment.SIZE;
                        } else {
                            i17 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i17;
                    } else {
                        j4 = j3;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 16) == 0) {
                            shapeM13370e = shape;
                            int i19 = composerMo14944y.mo14935p(shapeM13370e) ? 131072 : 65536;
                            i5 |= i19;
                        } else {
                            shapeM13370e = shape;
                        }
                        i5 |= i19;
                    } else {
                        shapeM13370e = shape;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 32) == 0 || !composerMo14944y.mo14935p(richTooltipColors)) {
                            i16 = 524288;
                        } else {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        i5 |= i16;
                    }
                    i10 = i4 & 64;
                    if (i10 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 128;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 256) != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((306783379 & i5) == 306783378 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            } else {
                                function6 = function2;
                            }
                            function7 = i8 == 0 ? function5 : null;
                            if ((i4 & 8) != 0) {
                                jM23590a = DpSize.INSTANCE.m23590a();
                                i5 &= -57345;
                            } else {
                                jM23590a = j4;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 32) != 0) {
                                richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                richTooltipColorsM13372g = richTooltipColors;
                            }
                            if (i10 != 0) {
                                fM14164a = ElevationTokens.f23024a.m14164a();
                            } else {
                                fM14164a = f3;
                            }
                            if (i12 != 0) {
                                fM14569d = RichTooltipTokens.f24033a.m14569d();
                            } else {
                                fM14569d = f4;
                            }
                            richTooltipColors2 = richTooltipColorsM13372g;
                            i15 = i5;
                            f5 = fM14164a;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 8) != 0) {
                                i5 &= -57345;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -458753;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -3670017;
                            }
                            modifier2 = modifier;
                            function6 = function2;
                            richTooltipColors2 = richTooltipColors;
                            fM14569d = f4;
                            function7 = function5;
                            jM23590a = j4;
                            i15 = i5;
                            f5 = f3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                        }
                        jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                        composerMo14944y.mo14936q(1472746423);
                        if (jM23590a != 9205357640488583168L) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                            Modifier.Companion companion = Modifier.INSTANCE;
                            zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                final long j6 = jM23590a;
                                objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                        return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j6, layoutCoordinates);
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierMo2732j0 = tooltipScope.mo13397a(companion, (Function2) objMo14909L).mo2732j0(modifier2);
                        } else {
                            modifierMo2732j0 = modifier2;
                        }
                        composerMo14944y.mo14933n();
                        function8 = function7;
                        int i20 = i15 >> 9;
                        SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13409b(Composer composer2, int i21) {
                                if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(317290958, i21, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                                }
                                RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                                TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                                TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM5393k = PaddingKt.m5393k(companion2, TooltipKt.m13380h(), 0.0f, 2, null);
                                Function2 function10 = function6;
                                Function2 function11 = function8;
                                RichTooltipColors richTooltipColors4 = richTooltipColors2;
                                Function2 function12 = function4;
                                Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                                Alignment.Companion companion3 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion3.m16919k(), composer2, 0);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion4.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                                Function2 function2M19970b = companion4.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                                composer2.mo14936q(955016030);
                                if (function10 != null) {
                                    Modifier modifierM4990h = AlignmentLineKt.m4990h(companion2, TooltipKt.m13377e(), 0.0f, 2, null);
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer2.mo14928i();
                                    if (composer2.getInserting()) {
                                        composer2.mo14915R(function0M19969a2);
                                    } else {
                                        composer2.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer2);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function10, composer2, ProvidedValue.f24868i);
                                    composer2.mo14926g();
                                    Unit unit = Unit.f175455a;
                                }
                                composer2.mo14933n();
                                Modifier modifierM13385m = TooltipKt.m13385m(companion2, function10 != null, function11 != null);
                                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                                int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a3);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                                ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                                int i22 = ProvidedValue.f24868i;
                                CompositionLocalKt.m15170c(providedValueArr, function12, composer2, i22);
                                composer2.mo14926g();
                                composer2.mo14936q(955039618);
                                if (function11 != null) {
                                    Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion2, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion3.m16923o(), false);
                                    int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                    Function0 function0M19969a4 = companion4.m19969a();
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer2.mo14928i();
                                    if (composer2.getInserting()) {
                                        composer2.mo14915R(function0M19969a4);
                                    } else {
                                        composer2.mo14924e();
                                    }
                                    Composer composerM15873a4 = Updater.m15873a(composer2);
                                    Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion4.m19971c());
                                    Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion4.m19973e());
                                    Function2 function2M19970b4 = companion4.m19970b();
                                    if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                        composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                        composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                    }
                                    Updater.m15877e(composerM15873a4, modifierM16934e4, companion4.m19972d());
                                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function11, composer2, i22);
                                    composer2.mo14926g();
                                    Unit unit2 = Unit.f175455a;
                                }
                                composer2.mo14933n();
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13409b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i20) | (i20 & 458752), 72);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function9 = function6;
                        j5 = jM23590a;
                        shapeM13370e = shapeM13370e;
                        f6 = f5;
                        richTooltipColors3 = richTooltipColors2;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier2 = modifier;
                        function9 = function2;
                        richTooltipColors3 = richTooltipColors;
                        fM14569d = f4;
                        function8 = function5;
                        j5 = j4;
                        f6 = f3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier3 = modifier2;
                        final Function2 function10 = function8;
                        final Shape shape2 = shapeM13370e;
                        final float f7 = fM14569d;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13410b(Composer composer2, int i21) {
                                Tooltip_androidKt.m13403b(tooltipScope, modifier3, function9, function10, j5, shape2, richTooltipColors3, f6, f7, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function5 = function3;
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if ((i4 & 8) == 0) {
                        i17 = Segment.SIZE;
                    } else {
                        i17 = Segment.SIZE;
                    }
                    i5 |= i17;
                } else {
                    j4 = j3;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 16) == 0) {
                        shapeM13370e = shape;
                        if (composerMo14944y.mo14935p(shapeM13370e)) {
                        }
                        i5 |= i19;
                    } else {
                        shapeM13370e = shape;
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 32) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i5 |= i16;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 256) != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j7 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j7, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j8 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j8, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion2, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i21 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i22) {
                            if ((i22 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i22, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion3, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function11 = function6;
                            Function2 function12 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function13 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion4 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion4.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion5.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion5.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion5.m19973e());
                            Function2 function2M19970b = companion5.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion5.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function11 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion3, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion5.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                Function2 function2M19970b2 = companion5.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function11, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion3, function11 != null, function12 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion5.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion5.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion5.m19973e());
                            Function2 function2M19970b3 = companion5.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion5.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i23 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function13, composer2, i23);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function12 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion3, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion5.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion5.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion5.m19973e());
                                Function2 function2M19970b4 = companion5.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion5.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function12, composer2, i23);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i21) | (i21 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j9 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j9, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j10 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j10, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion3, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i22 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i23, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion4, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function11 = function6;
                            Function2 function12 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function13 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion5 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion5.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion6.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion6.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion6.m19973e());
                            Function2 function2M19970b = companion6.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion6.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function11 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion4, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion5.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion6.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion6.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion6.m19973e());
                                Function2 function2M19970b2 = companion6.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion6.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function11, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion4, function11 != null, function12 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion5.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion6.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion6.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion6.m19973e());
                            Function2 function2M19970b3 = companion6.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion6.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i24 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function13, composer2, i24);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function12 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion4, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion5.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion6.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion6.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion6.m19973e());
                                Function2 function2M19970b4 = companion6.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion6.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function12, composer2, i24);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i22) | (i22 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final Function2 function11 = function8;
                    final Shape shape3 = shapeM13370e;
                    final float f8 = fM14569d;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13410b(Composer composer2, int i23) {
                            Tooltip_androidKt.m13403b(tooltipScope, modifier4, function9, function11, j5, shape3, richTooltipColors3, f6, f8, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            i8 = i4 & 4;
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
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if ((i4 & 8) == 0) {
                        i17 = Segment.SIZE;
                    } else {
                        i17 = Segment.SIZE;
                    }
                    i5 |= i17;
                } else {
                    j4 = j3;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 16) == 0) {
                        shapeM13370e = shape;
                        if (composerMo14944y.mo14935p(shapeM13370e)) {
                        }
                        i5 |= i19;
                    } else {
                        shapeM13370e = shape;
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 32) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i5 |= i16;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 256) != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j11 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j11, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j12 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j12, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion4, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i23 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i24) {
                            if ((i24 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i24, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion5 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion5, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function12 = function6;
                            Function2 function13 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function14 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion6 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion6.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion7.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion7.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion7.m19973e());
                            Function2 function2M19970b = companion7.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion7.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function12 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion5, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion6.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion7.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion7.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion7.m19973e());
                                Function2 function2M19970b2 = companion7.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion7.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function12, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion5, function12 != null, function13 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion6.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion7.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion7.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion7.m19973e());
                            Function2 function2M19970b3 = companion7.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion7.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i25 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function14, composer2, i25);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function13 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion5, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion6.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion7.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion7.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion7.m19973e());
                                Function2 function2M19970b4 = companion7.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion7.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function13, composer2, i25);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i23) | (i23 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j13 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j13, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j14 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j14, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion5, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i24 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i25) {
                            if ((i25 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i25, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion6, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function12 = function6;
                            Function2 function13 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function14 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion7 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion7.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion8.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion8.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion8.m19973e());
                            Function2 function2M19970b = companion8.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion8.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function12 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion6, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion7.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion8.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion8.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion8.m19973e());
                                Function2 function2M19970b2 = companion8.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion8.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function12, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion6, function12 != null, function13 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion7.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion8.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion8.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion8.m19973e());
                            Function2 function2M19970b3 = companion8.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion8.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i26 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function14, composer2, i26);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function13 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion6, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion7.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion8.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion8.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion8.m19973e());
                                Function2 function2M19970b4 = companion8.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion8.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function13, composer2, i26);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i24) | (i24 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final Function2 function12 = function8;
                    final Shape shape4 = shapeM13370e;
                    final float f9 = fM14569d;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13410b(Composer composer2, int i25) {
                            Tooltip_androidKt.m13403b(tooltipScope, modifier5, function9, function12, j5, shape4, richTooltipColors3, f6, f9, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            if ((i3 & 24576) == 0) {
                j4 = j3;
                if ((i4 & 8) == 0) {
                    i17 = Segment.SIZE;
                } else {
                    i17 = Segment.SIZE;
                }
                i5 |= i17;
            } else {
                j4 = j3;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 16) == 0) {
                    shapeM13370e = shape;
                    if (composerMo14944y.mo14935p(shapeM13370e)) {
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                i5 |= i19;
            } else {
                shapeM13370e = shape;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 32) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 256) != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j15 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j15, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j16 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j16, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion6, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i25 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i26) {
                        if ((i26 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i26, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion7, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function13 = function6;
                        Function2 function14 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function15 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion8 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion8.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion9.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion9.m19973e());
                        Function2 function2M19970b = companion9.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion9.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function13 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion7, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion8.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion9.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion9.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion9.m19973e());
                            Function2 function2M19970b2 = companion9.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion9.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function13, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion7, function13 != null, function14 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion8.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion9.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion9.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion9.m19973e());
                        Function2 function2M19970b3 = companion9.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion9.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i27 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function15, composer2, i27);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function14 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion7, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion8.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion9.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion9.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion9.m19973e());
                            Function2 function2M19970b4 = companion9.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion9.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function14, composer2, i27);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i25) | (i25 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j17 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j17, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j18 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j18, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion7, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i26 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i27, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion8, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function13 = function6;
                        Function2 function14 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function15 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion9 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion9.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion10.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion10.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion10.m19973e());
                        Function2 function2M19970b = companion10.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion10.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function13 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion8, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion9.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion10.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion10.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion10.m19973e());
                            Function2 function2M19970b2 = companion10.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion10.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function13, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion8, function13 != null, function14 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion9.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion10.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion10.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion10.m19973e());
                        Function2 function2M19970b3 = companion10.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion10.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i28 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function15, composer2, i28);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function14 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion8, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion9.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion10.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion10.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion10.m19973e());
                            Function2 function2M19970b4 = companion10.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion10.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function14, composer2, i28);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i26) | (i26 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final Function2 function13 = function8;
                final Shape shape5 = shapeM13370e;
                final float f10 = fM14569d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13410b(Composer composer2, int i27) {
                        Tooltip_androidKt.m13403b(tooltipScope, modifier6, function9, function13, j5, shape5, richTooltipColors3, f6, f10, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 2;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 4;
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
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if ((i4 & 8) == 0) {
                        i17 = Segment.SIZE;
                    } else {
                        i17 = Segment.SIZE;
                    }
                    i5 |= i17;
                } else {
                    j4 = j3;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 16) == 0) {
                        shapeM13370e = shape;
                        if (composerMo14944y.mo14935p(shapeM13370e)) {
                        }
                        i5 |= i19;
                    } else {
                        shapeM13370e = shape;
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 32) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i5 |= i16;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 256) != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j19 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j19, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j110 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j110, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion8, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i27 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i28) {
                            if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i28, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion9 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion9, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function14 = function6;
                            Function2 function15 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function16 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion10 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion10.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion11.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion11.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion11.m19973e());
                            Function2 function2M19970b = companion11.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion11.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function14 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion9, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion10.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion11.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion11.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion11.m19973e());
                                Function2 function2M19970b2 = companion11.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion11.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function14, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion9, function14 != null, function15 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion10.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion11.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion11.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion11.m19973e());
                            Function2 function2M19970b3 = companion11.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion11.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i29 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function16, composer2, i29);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function15 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion9, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion10.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion11.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion11.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion11.m19973e());
                                Function2 function2M19970b4 = companion11.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion11.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function15, composer2, i29);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i27) | (i27 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function2;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 8) != 0) {
                            jM23590a = DpSize.INSTANCE.m23590a();
                            i5 &= -57345;
                        } else {
                            jM23590a = j4;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 32) != 0) {
                            richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            richTooltipColorsM13372g = richTooltipColors;
                        }
                        if (i10 != 0) {
                            fM14164a = ElevationTokens.f23024a.m14164a();
                        } else {
                            fM14164a = f3;
                        }
                        if (i12 != 0) {
                            fM14569d = RichTooltipTokens.f24033a.m14569d();
                        } else {
                            fM14569d = f4;
                        }
                        richTooltipColors2 = richTooltipColorsM13372g;
                        i15 = i5;
                        f5 = fM14164a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                    }
                    jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                    composerMo14944y.mo14936q(1472746423);
                    if (jM23590a != 9205357640488583168L) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            final long j111 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j111, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final long j112 = jM23590a;
                            objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                    return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j112, layoutCoordinates);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierMo2732j0 = tooltipScope.mo13397a(companion9, (Function2) objMo14909L).mo2732j0(modifier2);
                    } else {
                        modifierMo2732j0 = modifier2;
                    }
                    composerMo14944y.mo14933n();
                    function8 = function7;
                    int i28 = i15 >> 9;
                    SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13409b(Composer composer2, int i29) {
                            if ((i29 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(317290958, i29, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                            }
                            RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                            TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                            TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                            Modifier.Companion companion10 = Modifier.INSTANCE;
                            Modifier modifierM5393k = PaddingKt.m5393k(companion10, TooltipKt.m13380h(), 0.0f, 2, null);
                            Function2 function14 = function6;
                            Function2 function15 = function8;
                            RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            Function2 function16 = function4;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion11 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion11.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                            ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion12.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion12.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion12.m19973e());
                            Function2 function2M19970b = companion12.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion12.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(955016030);
                            if (function14 != null) {
                                Modifier modifierM4990h = AlignmentLineKt.m4990h(companion10, TooltipKt.m13377e(), 0.0f, 2, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion11.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                                Function0 function0M19969a2 = companion12.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion12.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion12.m19973e());
                                Function2 function2M19970b2 = companion12.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion12.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function14, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                Unit unit = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            Modifier modifierM13385m = TooltipKt.m13385m(companion10, function14 != null, function15 != null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion11.m16923o(), false);
                            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                            Function0 function0M19969a3 = companion12.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a3);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion12.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion12.m19973e());
                            Function2 function2M19970b3 = companion12.m19970b();
                            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion12.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                            int i210 = ProvidedValue.f24868i;
                            CompositionLocalKt.m15170c(providedValueArr, function16, composer2, i210);
                            composer2.mo14926g();
                            composer2.mo14936q(955039618);
                            if (function15 != null) {
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion10, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion11.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                Function0 function0M19969a4 = companion12.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a4);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion12.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion12.m19973e());
                                Function2 function2M19970b4 = companion12.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion12.m19972d());
                                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function15, composer2, i210);
                                composer2.mo14926g();
                                Unit unit2 = Unit.f175455a;
                            }
                            composer2.mo14933n();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13409b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i28) | (i28 & 458752), 72);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function9 = function6;
                    j5 = jM23590a;
                    shapeM13370e = shapeM13370e;
                    f6 = f5;
                    richTooltipColors3 = richTooltipColors2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier2;
                    final Function2 function14 = function8;
                    final Shape shape6 = shapeM13370e;
                    final float f11 = fM14569d;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13410b(Composer composer2, int i29) {
                            Tooltip_androidKt.m13403b(tooltipScope, modifier7, function9, function14, j5, shape6, richTooltipColors3, f6, f11, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13410b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            if ((i3 & 24576) == 0) {
                j4 = j3;
                if ((i4 & 8) == 0) {
                    i17 = Segment.SIZE;
                } else {
                    i17 = Segment.SIZE;
                }
                i5 |= i17;
            } else {
                j4 = j3;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 16) == 0) {
                    shapeM13370e = shape;
                    if (composerMo14944y.mo14935p(shapeM13370e)) {
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                i5 |= i19;
            } else {
                shapeM13370e = shape;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 32) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 256) != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j113 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j113, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j114 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j114, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion10, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i29 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i210) {
                        if ((i210 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i210, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion11 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion11, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function15 = function6;
                        Function2 function16 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function17 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion12 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion12.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion13.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion13.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion13.m19973e());
                        Function2 function2M19970b = companion13.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion13.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function15 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion11, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion12.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion13.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion13.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion13.m19973e());
                            Function2 function2M19970b2 = companion13.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion13.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function15, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion11, function15 != null, function16 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion12.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion13.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion13.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion13.m19973e());
                        Function2 function2M19970b3 = companion13.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion13.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i211 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function17, composer2, i211);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function16 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion11, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion12.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion13.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion13.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion13.m19973e());
                            Function2 function2M19970b4 = companion13.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion13.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function16, composer2, i211);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i29) | (i29 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j115 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j115, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j116 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j116, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion11, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i210 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i211) {
                        if ((i211 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i211, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion12 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion12, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function15 = function6;
                        Function2 function16 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function17 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion13 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion13.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion14.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion14.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion14.m19973e());
                        Function2 function2M19970b = companion14.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion14.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function15 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion12, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion13.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion14.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion14.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion14.m19973e());
                            Function2 function2M19970b2 = companion14.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion14.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function15, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion12, function15 != null, function16 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion13.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion14.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion14.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion14.m19973e());
                        Function2 function2M19970b3 = companion14.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion14.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i212 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function17, composer2, i212);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function16 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion12, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion13.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion14.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion14.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion14.m19973e());
                            Function2 function2M19970b4 = companion14.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion14.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function16, composer2, i212);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i210) | (i210 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                final Function2 function15 = function8;
                final Shape shape7 = shapeM13370e;
                final float f12 = fM14569d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13410b(Composer composer2, int i211) {
                        Tooltip_androidKt.m13403b(tooltipScope, modifier8, function9, function15, j5, shape7, richTooltipColors3, f6, f12, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i8 = i4 & 4;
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
            if ((i3 & 24576) == 0) {
                j4 = j3;
                if ((i4 & 8) == 0) {
                    i17 = Segment.SIZE;
                } else {
                    i17 = Segment.SIZE;
                }
                i5 |= i17;
            } else {
                j4 = j3;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 16) == 0) {
                    shapeM13370e = shape;
                    if (composerMo14944y.mo14935p(shapeM13370e)) {
                    }
                    i5 |= i19;
                } else {
                    shapeM13370e = shape;
                }
                i5 |= i19;
            } else {
                shapeM13370e = shape;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 32) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 256) != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j117 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j117, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j118 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j118, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion12, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i211 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i212) {
                        if ((i212 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i212, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion13 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion13, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function16 = function6;
                        Function2 function17 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function18 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion14 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion14.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion15.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion15.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion15.m19973e());
                        Function2 function2M19970b = companion15.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion15.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function16 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion13, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion14.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion15.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion15.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion15.m19973e());
                            Function2 function2M19970b2 = companion15.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion15.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function16, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion13, function16 != null, function17 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion14.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion15.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion15.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion15.m19973e());
                        Function2 function2M19970b3 = companion15.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion15.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i213 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function18, composer2, i213);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function17 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion13, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion14.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion15.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion15.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion15.m19973e());
                            Function2 function2M19970b4 = companion15.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion15.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function17, composer2, i213);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i211) | (i211 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 8) != 0) {
                        jM23590a = DpSize.INSTANCE.m23590a();
                        i5 &= -57345;
                    } else {
                        jM23590a = j4;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 32) != 0) {
                        richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        richTooltipColorsM13372g = richTooltipColors;
                    }
                    if (i10 != 0) {
                        fM14164a = ElevationTokens.f23024a.m14164a();
                    } else {
                        fM14164a = f3;
                    }
                    if (i12 != 0) {
                        fM14569d = RichTooltipTokens.f24033a.m14569d();
                    } else {
                        fM14569d = f4;
                    }
                    richTooltipColors2 = richTooltipColorsM13372g;
                    i15 = i5;
                    f5 = fM14164a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
                }
                jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
                composerMo14944y.mo14936q(1472746423);
                if (jM23590a != 9205357640488583168L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        final long j119 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j119, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final long j1110 = jM23590a;
                        objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                                return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j1110, layoutCoordinates);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierMo2732j0 = tooltipScope.mo13397a(companion13, (Function2) objMo14909L).mo2732j0(modifier2);
                } else {
                    modifierMo2732j0 = modifier2;
                }
                composerMo14944y.mo14933n();
                function8 = function7;
                int i212 = i15 >> 9;
                SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13409b(Composer composer2, int i213) {
                        if ((i213 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(317290958, i213, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                        }
                        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                        TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                        TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                        Modifier.Companion companion14 = Modifier.INSTANCE;
                        Modifier modifierM5393k = PaddingKt.m5393k(companion14, TooltipKt.m13380h(), 0.0f, 2, null);
                        Function2 function16 = function6;
                        Function2 function17 = function8;
                        RichTooltipColors richTooltipColors4 = richTooltipColors2;
                        Function2 function18 = function4;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion15 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion15.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion16.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion16.m19973e());
                        Function2 function2M19970b = companion16.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion16.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(955016030);
                        if (function16 != null) {
                            Modifier modifierM4990h = AlignmentLineKt.m4990h(companion14, TooltipKt.m13377e(), 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion15.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                            Function0 function0M19969a2 = companion16.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion16.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion16.m19973e());
                            Function2 function2M19970b2 = companion16.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion16.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function16, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            Unit unit = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        Modifier modifierM13385m = TooltipKt.m13385m(companion14, function16 != null, function17 != null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion15.m16923o(), false);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                        Function0 function0M19969a3 = companion16.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion16.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion16.m19973e());
                        Function2 function2M19970b3 = companion16.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion16.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                        int i214 = ProvidedValue.f24868i;
                        CompositionLocalKt.m15170c(providedValueArr, function18, composer2, i214);
                        composer2.mo14926g();
                        composer2.mo14936q(955039618);
                        if (function17 != null) {
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion14, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion15.m16923o(), false);
                            int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            Function0 function0M19969a4 = companion16.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a4);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion16.m19971c());
                            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion16.m19973e());
                            Function2 function2M19970b4 = companion16.m19970b();
                            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                            }
                            Updater.m15877e(composerM15873a4, modifierM16934e4, companion16.m19972d());
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function17, composer2, i214);
                            composer2.mo14926g();
                            Unit unit2 = Unit.f175455a;
                        }
                        composer2.mo14933n();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i212) | (i212 & 458752), 72);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function9 = function6;
                j5 = jM23590a;
                shapeM13370e = shapeM13370e;
                f6 = f5;
                richTooltipColors3 = richTooltipColors2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                final Function2 function16 = function8;
                final Shape shape8 = shapeM13370e;
                final float f13 = fM14569d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13410b(Composer composer2, int i213) {
                        Tooltip_androidKt.m13403b(tooltipScope, modifier9, function9, function16, j5, shape8, richTooltipColors3, f6, f13, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function5 = function3;
        if ((i3 & 24576) == 0) {
            j4 = j3;
            if ((i4 & 8) == 0) {
                i17 = Segment.SIZE;
            } else {
                i17 = Segment.SIZE;
            }
            i5 |= i17;
        } else {
            j4 = j3;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 16) == 0) {
                shapeM13370e = shape;
                if (composerMo14944y.mo14935p(shapeM13370e)) {
                }
                i5 |= i19;
            } else {
                shapeM13370e = shape;
            }
            i5 |= i19;
        } else {
            shapeM13370e = shape;
        }
        if ((i3 & 1572864) != 0) {
            if ((i4 & 32) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i5 |= i16;
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i4 & 128;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((i4 & 256) != 0) {
            i5 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i14 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i14 = DriveFile.MODE_READ_ONLY;
            }
            i5 |= i14;
        }
        if ((306783379 & i5) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 8) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -57345;
                } else {
                    jM23590a = j4;
                }
                if ((i4 & 16) != 0) {
                    shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 32) != 0) {
                    richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    richTooltipColorsM13372g = richTooltipColors;
                }
                if (i10 != 0) {
                    fM14164a = ElevationTokens.f23024a.m14164a();
                } else {
                    fM14164a = f3;
                }
                if (i12 != 0) {
                    fM14569d = RichTooltipTokens.f24033a.m14569d();
                } else {
                    fM14569d = f4;
                }
                richTooltipColors2 = richTooltipColorsM13372g;
                i15 = i5;
                f5 = fM14164a;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 8) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -57345;
                } else {
                    jM23590a = j4;
                }
                if ((i4 & 16) != 0) {
                    shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 32) != 0) {
                    richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    richTooltipColorsM13372g = richTooltipColors;
                }
                if (i10 != 0) {
                    fM14164a = ElevationTokens.f23024a.m14164a();
                } else {
                    fM14164a = f3;
                }
                if (i12 != 0) {
                    fM14569d = RichTooltipTokens.f24033a.m14569d();
                } else {
                    fM14569d = f4;
                }
                richTooltipColors2 = richTooltipColorsM13372g;
                i15 = i5;
                f5 = fM14164a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
            }
            jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
            composerMo14944y.mo14936q(1472746423);
            if (jM23590a != 9205357640488583168L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                Modifier.Companion companion14 = Modifier.INSTANCE;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final long j1111 = jM23590a;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j1111, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final long j1112 = jM23590a;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j1112, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierMo2732j0 = tooltipScope.mo13397a(companion14, (Function2) objMo14909L).mo2732j0(modifier2);
            } else {
                modifierMo2732j0 = modifier2;
            }
            composerMo14944y.mo14933n();
            function8 = function7;
            int i213 = i15 >> 9;
            SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13409b(Composer composer2, int i214) {
                    if ((i214 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(317290958, i214, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                    }
                    RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                    TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                    TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    Modifier modifierM5393k = PaddingKt.m5393k(companion15, TooltipKt.m13380h(), 0.0f, 2, null);
                    Function2 function17 = function6;
                    Function2 function18 = function8;
                    RichTooltipColors richTooltipColors4 = richTooltipColors2;
                    Function2 function19 = function4;
                    Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                    Alignment.Companion companion16 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion16.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                    ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion17.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion17.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion17.m19973e());
                    Function2 function2M19970b = companion17.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion17.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(955016030);
                    if (function17 != null) {
                        Modifier modifierM4990h = AlignmentLineKt.m4990h(companion15, TooltipKt.m13377e(), 0.0f, 2, null);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion16.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                        Function0 function0M19969a2 = companion17.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion17.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion17.m19973e());
                        Function2 function2M19970b2 = companion17.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion17.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function17, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        Unit unit = Unit.f175455a;
                    }
                    composer2.mo14933n();
                    Modifier modifierM13385m = TooltipKt.m13385m(companion15, function17 != null, function18 != null);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion16.m16923o(), false);
                    int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                    Function0 function0M19969a3 = companion17.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a3);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a3 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion17.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion17.m19973e());
                    Function2 function2M19970b3 = companion17.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion17.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                    int i215 = ProvidedValue.f24868i;
                    CompositionLocalKt.m15170c(providedValueArr, function19, composer2, i215);
                    composer2.mo14926g();
                    composer2.mo14936q(955039618);
                    if (function18 != null) {
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion15, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                        MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion16.m16923o(), false);
                        int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        Function0 function0M19969a4 = companion17.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a4);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a4 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion17.m19971c());
                        Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion17.m19973e());
                        Function2 function2M19970b4 = companion17.m19970b();
                        if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                            composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                            composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                        }
                        Updater.m15877e(composerM15873a4, modifierM16934e4, companion17.m19972d());
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function18, composer2, i215);
                        composer2.mo14926g();
                        Unit unit2 = Unit.f175455a;
                    }
                    composer2.mo14933n();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13409b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i213) | (i213 & 458752), 72);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function9 = function6;
            j5 = jM23590a;
            shapeM13370e = shapeM13370e;
            f6 = f5;
            richTooltipColors3 = richTooltipColors2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 8) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -57345;
                } else {
                    jM23590a = j4;
                }
                if ((i4 & 16) != 0) {
                    shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 32) != 0) {
                    richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    richTooltipColorsM13372g = richTooltipColors;
                }
                if (i10 != 0) {
                    fM14164a = ElevationTokens.f23024a.m14164a();
                } else {
                    fM14164a = f3;
                }
                if (i12 != 0) {
                    fM14569d = RichTooltipTokens.f24033a.m14569d();
                } else {
                    fM14569d = f4;
                }
                richTooltipColors2 = richTooltipColorsM13372g;
                i15 = i5;
                f5 = fM14164a;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i8 == 0) {
                }
                if ((i4 & 8) != 0) {
                    jM23590a = DpSize.INSTANCE.m23590a();
                    i5 &= -57345;
                } else {
                    jM23590a = j4;
                }
                if ((i4 & 16) != 0) {
                    shapeM13370e = TooltipDefaults.f21825a.m13370e(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 32) != 0) {
                    richTooltipColorsM13372g = TooltipDefaults.f21825a.m13372g(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    richTooltipColorsM13372g = richTooltipColors;
                }
                if (i10 != 0) {
                    fM14164a = ElevationTokens.f23024a.m14164a();
                } else {
                    fM14164a = f3;
                }
                if (i12 != 0) {
                    fM14569d = RichTooltipTokens.f24033a.m14569d();
                } else {
                    fM14569d = f4;
                }
                richTooltipColors2 = richTooltipColorsM13372g;
                i15 = i5;
                f5 = fM14164a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1867454921, i15, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
            }
            jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), richTooltipColors2.getContainerColor(), C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(SurfaceKt.m12946g())).getValue() + f5), composerMo14944y, 0);
            composerMo14944y.mo14936q(1472746423);
            if (jM23590a != 9205357640488583168L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                Modifier.Companion companion15 = Modifier.INSTANCE;
                zMo14935p = composerMo14944y.mo14935p(density) | composerMo14944y.mo14911N(configuration) | composerMo14944y.mo14941v(jM11245a) | ((((i15 & 57344) ^ 24576) <= 16384 && composerMo14944y.mo14941v(jM23590a)) || (i15 & 24576) == 16384);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final long j1113 = jM23590a;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j1113, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final long j1114 = jM23590a;
                    objMo14909L = new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
                            return Tooltip_androidKt.m13405d(cacheDrawScope, CaretType.Rich, density, configuration, jM11245a, j1114, layoutCoordinates);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierMo2732j0 = tooltipScope.mo13397a(companion15, (Function2) objMo14909L).mo2732j0(modifier2);
            } else {
                modifierMo2732j0 = modifier2;
            }
            composerMo14944y.mo14933n();
            function8 = function7;
            int i214 = i15 >> 9;
            SurfaceKt.m12940a(SizeKt.m5478x(modifierMo2732j0, TooltipKt.m13384l(), TooltipKt.m13383k(), TooltipKt.m13381i(), 0.0f, 8, null), shapeM13370e, richTooltipColors2.getContainerColor(), 0L, f5, fM14569d, null, ComposableLambdaKt.m16516e(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13409b(Composer composer2, int i215) {
                    if ((i215 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(317290958, i215, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.android.kt:179)");
                    }
                    RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(richTooltipTokens.m14567b(), composer2, 6);
                    TextStyle textStyleM13460c2 = TypographyKt.m13460c(richTooltipTokens.m14572g(), composer2, 6);
                    TextStyle textStyleM13460c3 = TypographyKt.m13460c(richTooltipTokens.m14574i(), composer2, 6);
                    Modifier.Companion companion16 = Modifier.INSTANCE;
                    Modifier modifierM5393k = PaddingKt.m5393k(companion16, TooltipKt.m13380h(), 0.0f, 2, null);
                    Function2 function17 = function6;
                    Function2 function18 = function8;
                    RichTooltipColors richTooltipColors4 = richTooltipColors2;
                    Function2 function19 = function4;
                    Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                    Alignment.Companion companion17 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion17.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                    ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion18.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion18.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion18.m19973e());
                    Function2 function2M19970b = companion18.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion18.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(955016030);
                    if (function17 != null) {
                        Modifier modifierM4990h = AlignmentLineKt.m4990h(companion16, TooltipKt.m13377e(), 0.0f, 2, null);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion17.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM4990h);
                        Function0 function0M19969a2 = companion18.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion18.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion18.m19973e());
                        Function2 function2M19970b2 = companion18.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion18.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getTitleContentColor())), TextKt.m13182f().m15383d(textStyleM13460c2)}, function17, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        Unit unit = Unit.f175455a;
                    }
                    composer2.mo14933n();
                    Modifier modifierM13385m = TooltipKt.m13385m(companion16, function17 != null, function18 != null);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion17.m16923o(), false);
                    int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM13385m);
                    Function0 function0M19969a3 = companion18.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a3);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a3 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion18.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion18.m19973e());
                    Function2 function2M19970b3 = companion18.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion18.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getContentColor())), TextKt.m13182f().m15383d(textStyleM13460c3)};
                    int i216 = ProvidedValue.f24868i;
                    CompositionLocalKt.m15170c(providedValueArr, function19, composer2, i216);
                    composer2.mo14926g();
                    composer2.mo14936q(955039618);
                    if (function18 != null) {
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5468n(companion16, TooltipKt.m13376d(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.m13375c(), 7, null);
                        MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion17.m16923o(), false);
                        int iM14891a4 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        Function0 function0M19969a4 = companion18.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a4);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a4 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion18.m19971c());
                        Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion18.m19973e());
                        Function2 function2M19970b4 = companion18.m19970b();
                        if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                            composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                            composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                        }
                        Updater.m15877e(composerM15873a4, modifierM16934e4, companion18.m19972d());
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(richTooltipColors4.getActionContentColor())), TextKt.m13182f().m15383d(textStyleM13460c)}, function18, composer2, i216);
                        composer2.mo14926g();
                        Unit unit2 = Unit.f175455a;
                    }
                    composer2.mo14933n();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13409b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i15 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i214) | (i214 & 458752), 72);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function9 = function6;
            j5 = jM23590a;
            shapeM13370e = shapeM13370e;
            f6 = f5;
            richTooltipColors3 = richTooltipColors2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier10 = modifier2;
            final Function2 function17 = function8;
            final Shape shape9 = shapeM13370e;
            final float f14 = fM14569d;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13410b(Composer composer2, int i215) {
                    Tooltip_androidKt.m13403b(tooltipScope, modifier10, function9, function17, j5, shape9, richTooltipColors3, f6, f14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13410b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8 A[PHI: r15
      0x00c8: PHI (r15v2 long) = (r15v1 long), (r15v4 long) binds: [B:17:0x009a, B:19:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public static final DrawResult m13405d(CacheDrawScope cacheDrawScope, CaretType caretType, Density density, Configuration configuration, final long j3, long j4, final LayoutCoordinates layoutCoordinates) {
        long jM17475a;
        final Path pathM17686a = AndroidPath_androidKt.m17686a();
        if (layoutCoordinates != null) {
            int iMo4391b1 = density.mo4391b1(DpSize.m23585i(j4));
            int iMo4391b2 = density.mo4391b1(DpSize.m23586j(j4));
            int iMo4391b3 = density.mo4391b1(C1840Dp.m23553h(configuration.screenWidthDp));
            int iMo4391b4 = density.mo4391b1(TooltipKt.m13382j());
            Rect rectM19658c = LayoutCoordinatesKt.m19658c(layoutCoordinates);
            float fM17496o = rectM19658c.m17496o();
            float fM17497p = rectM19658c.m17497p();
            float fM17499r = rectM19658c.m17499r();
            float f3 = 2;
            float f4 = (fM17497p + fM17496o) / f3;
            float f5 = fM17497p - fM17496o;
            float fM17537i = Size.m17537i(cacheDrawScope.m17120b());
            float fM17535g = Size.m17535g(cacheDrawScope.m17120b());
            boolean z2 = (fM17499r - fM17535g) - ((float) iMo4391b4) < 0.0f;
            if (z2) {
                fM17535g = 0.0f;
            }
            if (caretType == CaretType.Plain) {
                float f6 = iMo4391b3;
                jM17475a = (fM17537i / f3) + f4 > f6 ? OffsetKt.m17475a(fM17537i - (f6 - f4), fM17535g) : OffsetKt.m17475a(f4 - Math.max(fM17496o - ((Size.m17537i(cacheDrawScope.m17120b()) / f3) - (f5 / f3)), 0.0f), fM17535g);
            } else {
                long jM17475a2 = OffsetKt.m17475a(f4 - fM17496o, fM17535g);
                float f7 = iMo4391b3;
                if (fM17496o + fM17537i > f7) {
                    float f8 = fM17497p - fM17537i;
                    jM17475a2 = OffsetKt.m17475a(f4 - f8, fM17535g);
                    if (f8 < 0.0f) {
                        float f9 = fM17537i / f3;
                        float f10 = f5 / f3;
                        if ((fM17496o - f9) + f10 <= 0.0f) {
                            jM17475a = OffsetKt.m17475a(f4, fM17535g);
                        } else {
                            jM17475a = (fM17497p + f9) - f10 >= f7 ? OffsetKt.m17475a(fM17537i - (f7 - f4), fM17535g) : OffsetKt.m17475a(f9, fM17535g);
                        }
                    } else {
                        jM17475a = jM17475a2;
                    }
                } else {
                    jM17475a = jM17475a2;
                }
            }
            if (z2) {
                pathM17686a.mo17656a(Offset.m17462m(jM17475a), Offset.m17463n(jM17475a));
                float f11 = iMo4391b2 / 2;
                pathM17686a.mo17657b(Offset.m17462m(jM17475a) + f11, Offset.m17463n(jM17475a));
                pathM17686a.mo17657b(Offset.m17462m(jM17475a), Offset.m17463n(jM17475a) - iMo4391b1);
                pathM17686a.mo17657b(Offset.m17462m(jM17475a) - f11, Offset.m17463n(jM17475a));
                pathM17686a.close();
            } else {
                pathM17686a.mo17656a(Offset.m17462m(jM17475a), Offset.m17463n(jM17475a));
                float f12 = iMo4391b2 / 2;
                pathM17686a.mo17657b(Offset.m17462m(jM17475a) + f12, Offset.m17463n(jM17475a));
                pathM17686a.mo17657b(Offset.m17462m(jM17475a), Offset.m17463n(jM17475a) + iMo4391b1);
                pathM17686a.mo17657b(Offset.m17462m(jM17475a) - f12, Offset.m17463n(jM17475a));
                pathM17686a.close();
            }
        }
        return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13412b(ContentDrawScope contentDrawScope) {
                if (layoutCoordinates != null) {
                    contentDrawScope.mo18457J0();
                    DrawScope.CC.m18470l(contentDrawScope, pathM17686a, j3, 0.0f, null, null, 0, 60, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13412b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }
}
