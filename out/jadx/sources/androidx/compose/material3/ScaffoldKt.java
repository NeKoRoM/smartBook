package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.SubcomposeLayoutKt;
import androidx.compose.p005ui.layout.SubcomposeMeasureScope;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a±\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0013\b\u0002\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0087\u0001\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\t2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u00042\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material3/FabPosition;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/WindowInsets;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "fabPosition", "snackbar", "fab", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "F", "FabSpacing", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScaffoldKt {

    /* JADX INFO: renamed from: a */
    private static final float f19720a = C1840Dp.m23553h(16);

    /* JADX WARN: Code duplicated, block: B:100:0x0114  */
    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0125  */
    /* JADX WARN: Code duplicated, block: B:107:0x0128  */
    /* JADX WARN: Code duplicated, block: B:111:0x0136  */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:117:0x015f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0186 A[PHI: r0 r2 r3 r5 r6 r7 r8 r9 r10
      0x0186: PHI (r0v13 androidx.compose.ui.Modifier) = (r0v10 androidx.compose.ui.Modifier), (r0v18 androidx.compose.ui.Modifier) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r2v7 kotlin.jvm.functions.Function2) = (r2v2 kotlin.jvm.functions.Function2), (r2v8 kotlin.jvm.functions.Function2) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r3v10 long) = (r3v6 long), (r3v11 long) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r5v7 kotlin.jvm.functions.Function2) = (r5v2 kotlin.jvm.functions.Function2), (r5v8 kotlin.jvm.functions.Function2) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r6v9 kotlin.jvm.functions.Function2) = (r6v4 kotlin.jvm.functions.Function2), (r6v10 kotlin.jvm.functions.Function2) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r7v10 kotlin.jvm.functions.Function2) = (r7v6 kotlin.jvm.functions.Function2), (r7v11 kotlin.jvm.functions.Function2) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r8v8 int) = (r8v4 int), (r8v9 int) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r9v19 int) = (r9v8 int), (r9v20 int) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r10v21 long) = (r10v5 long), (r10v4 long) binds: [B:157:0x01ed, B:129:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x018c  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0193  */
    /* JADX WARN: Code duplicated, block: B:136:0x019a  */
    /* JADX WARN: Code duplicated, block: B:138:0x019d  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:152:0x01da  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:161:0x0202  */
    /* JADX WARN: Code duplicated, block: B:164:0x0215  */
    /* JADX WARN: Code duplicated, block: B:166:0x021b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0225 A[PHI: r38
      0x0225: PHI (r38v2 long) = (r38v0 long), (r38v3 long) binds: [B:169:0x0223, B:167:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x0227  */
    /* JADX WARN: Code duplicated, block: B:174:0x022e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0236  */
    /* JADX WARN: Code duplicated, block: B:179:0x0249  */
    /* JADX WARN: Code duplicated, block: B:181:0x024f  */
    /* JADX WARN: Code duplicated, block: B:187:0x025e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0266  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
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
    public static final void m12534a(Modifier modifier, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i3, long j3, long j4, WindowInsets windowInsets, final Function3 function6, Composer composer, final int i4, final int i5) {
        int i6;
        Function2 function7;
        int i7;
        Function2 function8;
        int i8;
        int i9;
        int i10;
        int i11;
        Function2 function9;
        int i12;
        int i13;
        int i14;
        long jM11247c;
        int i15;
        Modifier modifier2;
        Function2 function2M11324a;
        Function2 function2M11325b;
        Function2 function2M11326c;
        Function2 function2M11327d;
        int iM11772a;
        int i16;
        long background;
        final WindowInsets windowInsetsM12533a;
        int i17;
        long j5;
        boolean z2;
        Object objMo14909L;
        final MutableWindowInsets mutableWindowInsets;
        boolean zMo14935p;
        Object objMo14909L2;
        long j6;
        final Function2 function10;
        final Function2 function11;
        final Function2 function12;
        WindowInsets windowInsets2;
        long j7;
        Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i18;
        int i19;
        Composer composerMo14944y = composer.mo14944y(-1219521777);
        int i20 = i5 & 1;
        if (i20 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i21 = i5 & 2;
        if (i21 == 0) {
            if ((i4 & 48) == 0) {
                function7 = function2;
                i6 |= composerMo14944y.mo14911N(function7) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    function8 = function3;
                    if (composerMo14944y.mo14911N(function8)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & 3072) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = C13781a.f101803n;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i4 & 24576) == 0) {
                            function9 = function5;
                            if (composerMo14944y.mo14911N(function9)) {
                                i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i12 = Segment.SIZE;
                            }
                            i6 |= i12;
                        }
                        i13 = i5 & 32;
                        if (i13 != 0) {
                            i6 |= 196608;
                        } else if ((i4 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i3)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i6 |= i14;
                        }
                        if ((i4 & 1572864) != 0) {
                            if ((i5 & 64) == 0 || !composerMo14944y.mo14941v(j3)) {
                                i19 = 524288;
                            } else {
                                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            }
                            i6 |= i19;
                        }
                        if ((i4 & 12582912) == 0) {
                            jM11247c = j4;
                            if ((i5 & 128) == 0 || !composerMo14944y.mo14941v(jM11247c)) {
                                i18 = 4194304;
                            } else {
                                i18 = 8388608;
                            }
                            i6 |= i18;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 100663296) != 0) {
                            i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                        }
                        if ((i5 & 512) != 0) {
                            if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                                if (composerMo14944y.mo14911N(function6)) {
                                    i15 = DriveFile.MODE_WRITE_ONLY;
                                } else {
                                    i15 = DriveFile.MODE_READ_ONLY;
                                }
                                i6 |= i15;
                            }
                            if ((i6 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14912O();
                                if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i20 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if (i21 != 0) {
                                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                    } else {
                                        function2M11324a = function7;
                                    }
                                    if (i7 != 0) {
                                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                    } else {
                                        function2M11325b = function8;
                                    }
                                    if (i9 != 0) {
                                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                    } else {
                                        function2M11326c = function4;
                                    }
                                    if (i11 != 0) {
                                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                    } else {
                                        function2M11327d = function9;
                                    }
                                    if (i13 != 0) {
                                        iM11772a = FabPosition.INSTANCE.m11772a();
                                    } else {
                                        iM11772a = i3;
                                    }
                                    if ((i5 & 64) != 0) {
                                        i16 = i6 & (-3670017);
                                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                    } else {
                                        i16 = i6;
                                        background = j3;
                                    }
                                    if ((i5 & 128) != 0) {
                                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                        i16 &= -29360129;
                                    }
                                    if ((i5 & 256) != 0) {
                                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                        i16 &= -234881025;
                                    }
                                    composerMo14944y.mo14903F();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                                    }
                                    i17 = (234881024 & i16) ^ 100663296;
                                    if (i17 > 67108864 || !composerMo14944y.mo14935p(windowInsetsM12533a)) {
                                        j5 = jM11247c;
                                        if ((i16 & 100663296) != 67108864) {
                                            z2 = false;
                                        }
                                        objMo14909L = composerMo14944y.mo14909L();
                                        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                            composerMo14944y.mo14902E(objMo14909L);
                                        }
                                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                                        objMo14909L2 = composerMo14944y.mo14909L();
                                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m12538b(WindowInsets windowInsets3) {
                                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets3));
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m12538b((WindowInsets) obj);
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composerMo14944y.mo14902E(objMo14909L2);
                                        }
                                        final int i22 = iM11772a;
                                        final Function2 function13 = function2M11324a;
                                        final Function2 function14 = function2M11326c;
                                        final Function2 function15 = function2M11327d;
                                        final Function2 function16 = function2M11325b;
                                        int i23 = i16 >> 12;
                                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12539b(Composer composer2, int i24) {
                                                if ((i24 & 3) == 2 && composer2.mo14921b()) {
                                                    composer2.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-1979205334, i24, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                                }
                                                ScaffoldKt.m12535b(i22, function13, function6, function14, function15, mutableWindowInsets, function16, composer2, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composerMo14944y, 54), composerMo14944y, (i23 & 896) | 12582912 | (i23 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                        j6 = background;
                                        function10 = function2M11325b;
                                        function11 = function2M11326c;
                                        function12 = function2M11327d;
                                        windowInsets2 = windowInsetsM12533a;
                                        j7 = j5;
                                        function7 = function2M11324a;
                                        modifier3 = modifier2;
                                    } else {
                                        j5 = jM11247c;
                                    }
                                    z2 = true;
                                    objMo14909L = composerMo14944y.mo14909L();
                                    if (z2) {
                                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                        composerMo14944y.mo14902E(objMo14909L);
                                    } else {
                                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                        composerMo14944y.mo14902E(objMo14909L);
                                    }
                                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                                    objMo14909L2 = composerMo14944y.mo14909L();
                                    if (zMo14935p) {
                                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12538b(WindowInsets windowInsets3) {
                                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets3));
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m12538b((WindowInsets) obj);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composerMo14944y.mo14902E(objMo14909L2);
                                    } else {
                                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12538b(WindowInsets windowInsets3) {
                                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets3));
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m12538b((WindowInsets) obj);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composerMo14944y.mo14902E(objMo14909L2);
                                    }
                                    final int i24 = iM11772a;
                                    final Function2 function17 = function2M11324a;
                                    final Function2 function18 = function2M11326c;
                                    final Function2 function19 = function2M11327d;
                                    final Function2 function110 = function2M11325b;
                                    int i25 = i16 >> 12;
                                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12539b(Composer composer2, int i26) {
                                            if ((i26 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1979205334, i26, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                            }
                                            ScaffoldKt.m12535b(i24, function17, function6, function18, function19, mutableWindowInsets, function110, composer2, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12539b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54), composerMo14944y, (i25 & 896) | 12582912 | (i25 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    j6 = background;
                                    function10 = function2M11325b;
                                    function11 = function2M11326c;
                                    function12 = function2M11327d;
                                    windowInsets2 = windowInsetsM12533a;
                                    j7 = j5;
                                    function7 = function2M11324a;
                                    modifier3 = modifier2;
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i5 & 64) != 0) {
                                        i6 &= -3670017;
                                    }
                                    if ((i5 & 128) != 0) {
                                        i6 &= -29360129;
                                    }
                                    if ((i5 & 256) != 0) {
                                        i6 &= -234881025;
                                    }
                                    modifier2 = modifier;
                                    i16 = i6;
                                    function2M11324a = function7;
                                    function2M11325b = function8;
                                    function2M11327d = function9;
                                    function2M11326c = function4;
                                    iM11772a = i3;
                                    background = j3;
                                }
                                windowInsetsM12533a = windowInsets;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                                }
                                i17 = (234881024 & i16) ^ 100663296;
                                if (i17 > 67108864) {
                                    j5 = jM11247c;
                                    if ((i16 & 100663296) != 67108864) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else {
                                    j5 = jM11247c;
                                    if ((i16 & 100663296) != 67108864) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z2) {
                                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                    composerMo14944y.mo14902E(objMo14909L);
                                } else {
                                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (zMo14935p) {
                                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12538b(WindowInsets windowInsets3) {
                                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets3));
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12538b((WindowInsets) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L2);
                                } else {
                                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12538b(WindowInsets windowInsets3) {
                                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets3));
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12538b((WindowInsets) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                final int i26 = iM11772a;
                                final Function2 function111 = function2M11324a;
                                final Function2 function112 = function2M11326c;
                                final Function2 function113 = function2M11327d;
                                final Function2 function114 = function2M11325b;
                                int i27 = i16 >> 12;
                                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12539b(Composer composer2, int i28) {
                                        if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1979205334, i28, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m12535b(i26, function111, function6, function112, function113, mutableWindowInsets, function114, composer2, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12539b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, (i27 & 896) | 12582912 | (i27 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                j6 = background;
                                function10 = function2M11325b;
                                function11 = function2M11326c;
                                function12 = function2M11327d;
                                windowInsets2 = windowInsetsM12533a;
                                j7 = j5;
                                function7 = function2M11324a;
                                modifier3 = modifier2;
                            } else {
                                composerMo14944y.mo14930k();
                                modifier3 = modifier;
                                function11 = function4;
                                windowInsets2 = windowInsets;
                                function10 = function8;
                                function12 = function9;
                                iM11772a = i3;
                                j7 = jM11247c;
                                j6 = j3;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                final Modifier modifier4 = modifier3;
                                final Function2 function20 = function7;
                                final int i28 = iM11772a;
                                final long j8 = j6;
                                final long j9 = j7;
                                final WindowInsets windowInsets3 = windowInsets2;
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12540b(Composer composer2, int i29) {
                                        ScaffoldKt.m12534a(modifier4, function20, function10, function11, function12, i28, j8, j9, windowInsets3, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12540b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i6 |= DriveFile.MODE_READ_WRITE;
                        if ((i6 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets4) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets4));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets4) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets4));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i29 = iM11772a;
                            final Function2 function115 = function2M11324a;
                            final Function2 function116 = function2M11326c;
                            final Function2 function117 = function2M11327d;
                            final Function2 function118 = function2M11325b;
                            int i210 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i211) {
                                    if ((i211 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i211, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i29, function115, function6, function116, function117, mutableWindowInsets, function118, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i210 & 896) | 12582912 | (i210 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets4) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets4));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets4) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets4));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i211 = iM11772a;
                            final Function2 function119 = function2M11324a;
                            final Function2 function1110 = function2M11326c;
                            final Function2 function1111 = function2M11327d;
                            final Function2 function1112 = function2M11325b;
                            int i212 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i213) {
                                    if ((i213 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i213, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i211, function119, function6, function1110, function1111, mutableWindowInsets, function1112, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i212 & 896) | 12582912 | (i212 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier5 = modifier3;
                            final Function2 function21 = function7;
                            final int i213 = iM11772a;
                            final long j10 = j6;
                            final long j11 = j7;
                            final WindowInsets windowInsets4 = windowInsets2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12540b(Composer composer2, int i214) {
                                    ScaffoldKt.m12534a(modifier5, function21, function10, function11, function12, i213, j10, j11, windowInsets4, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12540b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= 24576;
                    function9 = function5;
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        i6 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i6 |= i14;
                    }
                    if ((i4 & 1572864) != 0) {
                        if ((i5 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i6 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        jM11247c = j4;
                        if ((i5 & 128) == 0) {
                            i18 = 4194304;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 100663296) != 0) {
                        i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function6)) {
                                i15 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i15 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i15;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets5) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets5));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets5) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets5));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i214 = iM11772a;
                            final Function2 function1113 = function2M11324a;
                            final Function2 function1114 = function2M11326c;
                            final Function2 function1115 = function2M11327d;
                            final Function2 function1116 = function2M11325b;
                            int i215 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i216) {
                                    if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i216, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i214, function1113, function6, function1114, function1115, mutableWindowInsets, function1116, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i215 & 896) | 12582912 | (i215 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets5) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets5));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets5) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets5));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i216 = iM11772a;
                            final Function2 function1117 = function2M11324a;
                            final Function2 function1118 = function2M11326c;
                            final Function2 function1119 = function2M11327d;
                            final Function2 function11110 = function2M11325b;
                            int i217 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i218) {
                                    if ((i218 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i218, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i216, function1117, function6, function1118, function1119, mutableWindowInsets, function11110, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i217 & 896) | 12582912 | (i217 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier6 = modifier3;
                            final Function2 function22 = function7;
                            final int i218 = iM11772a;
                            final long j12 = j6;
                            final long j13 = j7;
                            final WindowInsets windowInsets5 = windowInsets2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12540b(Composer composer2, int i219) {
                                    ScaffoldKt.m12534a(modifier6, function22, function10, function11, function12, i218, j12, j13, windowInsets5, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12540b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets6) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets6));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets6) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets6));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i219 = iM11772a;
                        final Function2 function11111 = function2M11324a;
                        final Function2 function11112 = function2M11326c;
                        final Function2 function11113 = function2M11327d;
                        final Function2 function11114 = function2M11325b;
                        int i2110 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2111) {
                                if ((i2111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i219, function11111, function6, function11112, function11113, mutableWindowInsets, function11114, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2110 & 896) | 12582912 | (i2110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets6) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets6));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets6) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets6));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2111 = iM11772a;
                        final Function2 function11115 = function2M11324a;
                        final Function2 function11116 = function2M11326c;
                        final Function2 function11117 = function2M11327d;
                        final Function2 function11118 = function2M11325b;
                        int i2112 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2113) {
                                if ((i2113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2111, function11115, function6, function11116, function11117, mutableWindowInsets, function11118, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2112 & 896) | 12582912 | (i2112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier3;
                        final Function2 function23 = function7;
                        final int i2113 = iM11772a;
                        final long j14 = j6;
                        final long j15 = j7;
                        final WindowInsets windowInsets6 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i2114) {
                                ScaffoldKt.m12534a(modifier7, function23, function10, function11, function12, i2113, j14, j15, windowInsets6, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 3072;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        function9 = function5;
                        if (composerMo14944y.mo14911N(function9)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        i6 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i6 |= i14;
                    }
                    if ((i4 & 1572864) != 0) {
                        if ((i5 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i6 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        jM11247c = j4;
                        if ((i5 & 128) == 0) {
                            i18 = 4194304;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 100663296) != 0) {
                        i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function6)) {
                                i15 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i15 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i15;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets7) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets7));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets7) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets7));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i2114 = iM11772a;
                            final Function2 function11119 = function2M11324a;
                            final Function2 function111110 = function2M11326c;
                            final Function2 function111111 = function2M11327d;
                            final Function2 function111112 = function2M11325b;
                            int i2115 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i2116) {
                                    if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i2116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i2114, function11119, function6, function111110, function111111, mutableWindowInsets, function111112, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i2115 & 896) | 12582912 | (i2115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets7) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets7));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets7) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets7));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i2116 = iM11772a;
                            final Function2 function111113 = function2M11324a;
                            final Function2 function111114 = function2M11326c;
                            final Function2 function111115 = function2M11327d;
                            final Function2 function111116 = function2M11325b;
                            int i2117 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i2118) {
                                    if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i2118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i2116, function111113, function6, function111114, function111115, mutableWindowInsets, function111116, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i2117 & 896) | 12582912 | (i2117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier8 = modifier3;
                            final Function2 function24 = function7;
                            final int i2118 = iM11772a;
                            final long j16 = j6;
                            final long j17 = j7;
                            final WindowInsets windowInsets7 = windowInsets2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12540b(Composer composer2, int i2119) {
                                    ScaffoldKt.m12534a(modifier8, function24, function10, function11, function12, i2118, j16, j17, windowInsets7, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12540b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets8) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets8));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets8) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets8));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2119 = iM11772a;
                        final Function2 function111117 = function2M11324a;
                        final Function2 function111118 = function2M11326c;
                        final Function2 function111119 = function2M11327d;
                        final Function2 function1111110 = function2M11325b;
                        int i21110 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111) {
                                if ((i21111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2119, function111117, function6, function111118, function111119, mutableWindowInsets, function1111110, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21110 & 896) | 12582912 | (i21110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets8) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets8));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets8) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets8));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111 = iM11772a;
                        final Function2 function1111111 = function2M11324a;
                        final Function2 function1111112 = function2M11326c;
                        final Function2 function1111113 = function2M11327d;
                        final Function2 function1111114 = function2M11325b;
                        int i21112 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21113) {
                                if ((i21113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111, function1111111, function6, function1111112, function1111113, mutableWindowInsets, function1111114, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21112 & 896) | 12582912 | (i21112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier3;
                        final Function2 function25 = function7;
                        final int i21113 = iM11772a;
                        final long j18 = j6;
                        final long j19 = j7;
                        final WindowInsets windowInsets8 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21114) {
                                ScaffoldKt.m12534a(modifier9, function25, function10, function11, function12, i21113, j18, j19, windowInsets8, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                function9 = function5;
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets9) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets9));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets9) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets9));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21114 = iM11772a;
                        final Function2 function1111115 = function2M11324a;
                        final Function2 function1111116 = function2M11326c;
                        final Function2 function1111117 = function2M11327d;
                        final Function2 function1111118 = function2M11325b;
                        int i21115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21116) {
                                if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21114, function1111115, function6, function1111116, function1111117, mutableWindowInsets, function1111118, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21115 & 896) | 12582912 | (i21115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets9) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets9));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets9) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets9));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21116 = iM11772a;
                        final Function2 function1111119 = function2M11324a;
                        final Function2 function11111110 = function2M11326c;
                        final Function2 function11111111 = function2M11327d;
                        final Function2 function11111112 = function2M11325b;
                        int i21117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21118) {
                                if ((i21118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21116, function1111119, function6, function11111110, function11111111, mutableWindowInsets, function11111112, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21117 & 896) | 12582912 | (i21117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier10 = modifier3;
                        final Function2 function26 = function7;
                        final int i21118 = iM11772a;
                        final long j110 = j6;
                        final long j111 = j7;
                        final WindowInsets windowInsets9 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21119) {
                                ScaffoldKt.m12534a(modifier10, function26, function10, function11, function12, i21118, j110, j111, windowInsets9, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets10) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets10));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets10) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets10));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i21119 = iM11772a;
                    final Function2 function11111113 = function2M11324a;
                    final Function2 function11111114 = function2M11326c;
                    final Function2 function11111115 = function2M11327d;
                    final Function2 function11111116 = function2M11325b;
                    int i211110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111) {
                            if ((i211111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i21119, function11111113, function6, function11111114, function11111115, mutableWindowInsets, function11111116, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211110 & 896) | 12582912 | (i211110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets10) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets10));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets10) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets10));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111 = iM11772a;
                    final Function2 function11111117 = function2M11324a;
                    final Function2 function11111118 = function2M11326c;
                    final Function2 function11111119 = function2M11327d;
                    final Function2 function111111110 = function2M11325b;
                    int i211112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211113) {
                            if ((i211113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111, function11111117, function6, function11111118, function11111119, mutableWindowInsets, function111111110, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211112 & 896) | 12582912 | (i211112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier3;
                    final Function2 function27 = function7;
                    final int i211113 = iM11772a;
                    final long j112 = j6;
                    final long j113 = j7;
                    final WindowInsets windowInsets10 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211114) {
                            ScaffoldKt.m12534a(modifier11, function27, function10, function11, function12, i211113, j112, j113, windowInsets10, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 384;
            function8 = function3;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        function9 = function5;
                        if (composerMo14944y.mo14911N(function9)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        i6 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i6 |= i14;
                    }
                    if ((i4 & 1572864) != 0) {
                        if ((i5 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i6 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        jM11247c = j4;
                        if ((i5 & 128) == 0) {
                            i18 = 4194304;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 100663296) != 0) {
                        i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function6)) {
                                i15 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i15 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i15;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets11) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets11));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets11) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets11));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i211114 = iM11772a;
                            final Function2 function111111111 = function2M11324a;
                            final Function2 function111111112 = function2M11326c;
                            final Function2 function111111113 = function2M11327d;
                            final Function2 function111111114 = function2M11325b;
                            int i211115 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i211116) {
                                    if ((i211116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i211116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i211114, function111111111, function6, function111111112, function111111113, mutableWindowInsets, function111111114, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i211115 & 896) | 12582912 | (i211115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets11) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets11));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets11) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets11));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i211116 = iM11772a;
                            final Function2 function111111115 = function2M11324a;
                            final Function2 function111111116 = function2M11326c;
                            final Function2 function111111117 = function2M11327d;
                            final Function2 function111111118 = function2M11325b;
                            int i211117 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i211118) {
                                    if ((i211118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i211118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i211116, function111111115, function6, function111111116, function111111117, mutableWindowInsets, function111111118, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i211117 & 896) | 12582912 | (i211117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier12 = modifier3;
                            final Function2 function28 = function7;
                            final int i211118 = iM11772a;
                            final long j114 = j6;
                            final long j115 = j7;
                            final WindowInsets windowInsets11 = windowInsets2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12540b(Composer composer2, int i211119) {
                                    ScaffoldKt.m12534a(modifier12, function28, function10, function11, function12, i211118, j114, j115, windowInsets11, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12540b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets12) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets12));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets12) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets12));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i211119 = iM11772a;
                        final Function2 function111111119 = function2M11324a;
                        final Function2 function1111111110 = function2M11326c;
                        final Function2 function1111111111 = function2M11327d;
                        final Function2 function1111111112 = function2M11325b;
                        int i2111110 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2111111) {
                                if ((i2111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i211119, function111111119, function6, function1111111110, function1111111111, mutableWindowInsets, function1111111112, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2111110 & 896) | 12582912 | (i2111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets12) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets12));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets12) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets12));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2111111 = iM11772a;
                        final Function2 function1111111113 = function2M11324a;
                        final Function2 function1111111114 = function2M11326c;
                        final Function2 function1111111115 = function2M11327d;
                        final Function2 function1111111116 = function2M11325b;
                        int i2111112 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2111113) {
                                if ((i2111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2111111, function1111111113, function6, function1111111114, function1111111115, mutableWindowInsets, function1111111116, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2111112 & 896) | 12582912 | (i2111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier3;
                        final Function2 function29 = function7;
                        final int i2111113 = iM11772a;
                        final long j116 = j6;
                        final long j117 = j7;
                        final WindowInsets windowInsets12 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i2111114) {
                                ScaffoldKt.m12534a(modifier13, function29, function10, function11, function12, i2111113, j116, j117, windowInsets12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                function9 = function5;
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets13) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets13));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets13) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets13));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2111114 = iM11772a;
                        final Function2 function1111111117 = function2M11324a;
                        final Function2 function1111111118 = function2M11326c;
                        final Function2 function1111111119 = function2M11327d;
                        final Function2 function11111111110 = function2M11325b;
                        int i2111115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2111116) {
                                if ((i2111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2111114, function1111111117, function6, function1111111118, function1111111119, mutableWindowInsets, function11111111110, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2111115 & 896) | 12582912 | (i2111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets13) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets13));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets13) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets13));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2111116 = iM11772a;
                        final Function2 function11111111111 = function2M11324a;
                        final Function2 function11111111112 = function2M11326c;
                        final Function2 function11111111113 = function2M11327d;
                        final Function2 function11111111114 = function2M11325b;
                        int i2111117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i2111118) {
                                if ((i2111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i2111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2111116, function11111111111, function6, function11111111112, function11111111113, mutableWindowInsets, function11111111114, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2111117 & 896) | 12582912 | (i2111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier14 = modifier3;
                        final Function2 function210 = function7;
                        final int i2111118 = iM11772a;
                        final long j118 = j6;
                        final long j119 = j7;
                        final WindowInsets windowInsets13 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i2111119) {
                                ScaffoldKt.m12534a(modifier14, function210, function10, function11, function12, i2111118, j118, j119, windowInsets13, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets14) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets14));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets14) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets14));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111119 = iM11772a;
                    final Function2 function11111111115 = function2M11324a;
                    final Function2 function11111111116 = function2M11326c;
                    final Function2 function11111111117 = function2M11327d;
                    final Function2 function11111111118 = function2M11325b;
                    int i21111110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i21111111) {
                            if ((i21111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i21111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111119, function11111111115, function6, function11111111116, function11111111117, mutableWindowInsets, function11111111118, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21111110 & 896) | 12582912 | (i21111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets14) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets14));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets14) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets14));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i21111111 = iM11772a;
                    final Function2 function11111111119 = function2M11324a;
                    final Function2 function111111111110 = function2M11326c;
                    final Function2 function111111111111 = function2M11327d;
                    final Function2 function111111111112 = function2M11325b;
                    int i21111112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i21111113) {
                            if ((i21111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i21111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i21111111, function11111111119, function6, function111111111110, function111111111111, mutableWindowInsets, function111111111112, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21111112 & 896) | 12582912 | (i21111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier3;
                    final Function2 function211 = function7;
                    final int i21111113 = iM11772a;
                    final long j1110 = j6;
                    final long j1111 = j7;
                    final WindowInsets windowInsets14 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i21111114) {
                            ScaffoldKt.m12534a(modifier15, function211, function10, function11, function12, i21111113, j1110, j1111, windowInsets14, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    function9 = function5;
                    if (composerMo14944y.mo14911N(function9)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets15) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets15));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets15) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets15));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111114 = iM11772a;
                        final Function2 function111111111113 = function2M11324a;
                        final Function2 function111111111114 = function2M11326c;
                        final Function2 function111111111115 = function2M11327d;
                        final Function2 function111111111116 = function2M11325b;
                        int i21111115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111116) {
                                if ((i21111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111114, function111111111113, function6, function111111111114, function111111111115, mutableWindowInsets, function111111111116, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111115 & 896) | 12582912 | (i21111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets15) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets15));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets15) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets15));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111116 = iM11772a;
                        final Function2 function111111111117 = function2M11324a;
                        final Function2 function111111111118 = function2M11326c;
                        final Function2 function111111111119 = function2M11327d;
                        final Function2 function1111111111110 = function2M11325b;
                        int i21111117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111118) {
                                if ((i21111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111116, function111111111117, function6, function111111111118, function111111111119, mutableWindowInsets, function1111111111110, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111117 & 896) | 12582912 | (i21111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier16 = modifier3;
                        final Function2 function212 = function7;
                        final int i21111118 = iM11772a;
                        final long j1112 = j6;
                        final long j1113 = j7;
                        final WindowInsets windowInsets15 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21111119) {
                                ScaffoldKt.m12534a(modifier16, function212, function10, function11, function12, i21111118, j1112, j1113, windowInsets15, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets16) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets16));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets16) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets16));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i21111119 = iM11772a;
                    final Function2 function1111111111111 = function2M11324a;
                    final Function2 function1111111111112 = function2M11326c;
                    final Function2 function1111111111113 = function2M11327d;
                    final Function2 function1111111111114 = function2M11325b;
                    int i211111110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111) {
                            if ((i211111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i21111119, function1111111111111, function6, function1111111111112, function1111111111113, mutableWindowInsets, function1111111111114, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111110 & 896) | 12582912 | (i211111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets16) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets16));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets16) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets16));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111 = iM11772a;
                    final Function2 function1111111111115 = function2M11324a;
                    final Function2 function1111111111116 = function2M11326c;
                    final Function2 function1111111111117 = function2M11327d;
                    final Function2 function1111111111118 = function2M11325b;
                    int i211111112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111113) {
                            if ((i211111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111, function1111111111115, function6, function1111111111116, function1111111111117, mutableWindowInsets, function1111111111118, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111112 & 896) | 12582912 | (i211111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier3;
                    final Function2 function213 = function7;
                    final int i211111113 = iM11772a;
                    final long j1114 = j6;
                    final long j1115 = j7;
                    final WindowInsets windowInsets16 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211111114) {
                            ScaffoldKt.m12534a(modifier17, function213, function10, function11, function12, i211111113, j1114, j1115, windowInsets16, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            function9 = function5;
            i13 = i5 & 32;
            if (i13 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i6 |= i14;
            }
            if ((i4 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i6 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                jM11247c = j4;
                if ((i5 & 128) == 0) {
                    i18 = 4194304;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            } else {
                jM11247c = j4;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i5 & 512) != 0) {
                if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i15 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i15 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i15;
                }
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets17) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets17));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets17) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets17));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111114 = iM11772a;
                    final Function2 function1111111111119 = function2M11324a;
                    final Function2 function11111111111110 = function2M11326c;
                    final Function2 function11111111111111 = function2M11327d;
                    final Function2 function11111111111112 = function2M11325b;
                    int i211111115 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111116) {
                            if ((i211111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111114, function1111111111119, function6, function11111111111110, function11111111111111, mutableWindowInsets, function11111111111112, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111115 & 896) | 12582912 | (i211111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets17) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets17));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets17) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets17));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111116 = iM11772a;
                    final Function2 function11111111111113 = function2M11324a;
                    final Function2 function11111111111114 = function2M11326c;
                    final Function2 function11111111111115 = function2M11327d;
                    final Function2 function11111111111116 = function2M11325b;
                    int i211111117 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111118) {
                            if ((i211111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111116, function11111111111113, function6, function11111111111114, function11111111111115, mutableWindowInsets, function11111111111116, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111117 & 896) | 12582912 | (i211111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier18 = modifier3;
                    final Function2 function214 = function7;
                    final int i211111118 = iM11772a;
                    final long j1116 = j6;
                    final long j1117 = j7;
                    final WindowInsets windowInsets17 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211111119) {
                            ScaffoldKt.m12534a(modifier18, function214, function10, function11, function12, i211111118, j1116, j1117, windowInsets17, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i6 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets18) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets18));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets18) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets18));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i211111119 = iM11772a;
                final Function2 function11111111111117 = function2M11324a;
                final Function2 function11111111111118 = function2M11326c;
                final Function2 function11111111111119 = function2M11327d;
                final Function2 function111111111111110 = function2M11325b;
                int i2111111110 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i2111111111) {
                        if ((i2111111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i2111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i211111119, function11111111111117, function6, function11111111111118, function11111111111119, mutableWindowInsets, function111111111111110, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111111110 & 896) | 12582912 | (i2111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets18) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets18));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets18) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets18));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i2111111111 = iM11772a;
                final Function2 function111111111111111 = function2M11324a;
                final Function2 function111111111111112 = function2M11326c;
                final Function2 function111111111111113 = function2M11327d;
                final Function2 function111111111111114 = function2M11325b;
                int i2111111112 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i2111111113) {
                        if ((i2111111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i2111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i2111111111, function111111111111111, function6, function111111111111112, function111111111111113, mutableWindowInsets, function111111111111114, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111111112 & 896) | 12582912 | (i2111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier19 = modifier3;
                final Function2 function215 = function7;
                final int i2111111113 = iM11772a;
                final long j1118 = j6;
                final long j1119 = j7;
                final WindowInsets windowInsets18 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12540b(Composer composer2, int i2111111114) {
                        ScaffoldKt.m12534a(modifier19, function215, function10, function11, function12, i2111111113, j1118, j1119, windowInsets18, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        function7 = function2;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                function8 = function3;
                if (composerMo14944y.mo14911N(function8)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        function9 = function5;
                        if (composerMo14944y.mo14911N(function9)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        i6 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i6 |= i14;
                    }
                    if ((i4 & 1572864) != 0) {
                        if ((i5 & 64) == 0) {
                            i19 = 524288;
                        } else {
                            i19 = 524288;
                        }
                        i6 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        jM11247c = j4;
                        if ((i5 & 128) == 0) {
                            i18 = 4194304;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 100663296) != 0) {
                        i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function6)) {
                                i15 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i15 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i15;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets19) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets19));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets19) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets19));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i2111111114 = iM11772a;
                            final Function2 function111111111111115 = function2M11324a;
                            final Function2 function111111111111116 = function2M11326c;
                            final Function2 function111111111111117 = function2M11327d;
                            final Function2 function111111111111118 = function2M11325b;
                            int i2111111115 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i2111111116) {
                                    if ((i2111111116 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i2111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i2111111114, function111111111111115, function6, function111111111111116, function111111111111117, mutableWindowInsets, function111111111111118, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i2111111115 & 896) | 12582912 | (i2111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i4 & 1) != 0) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            } else {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i21 != 0) {
                                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                                } else {
                                    function2M11324a = function7;
                                }
                                if (i7 != 0) {
                                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                                } else {
                                    function2M11325b = function8;
                                }
                                if (i9 != 0) {
                                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                                } else {
                                    function2M11326c = function4;
                                }
                                if (i11 != 0) {
                                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                                } else {
                                    function2M11327d = function9;
                                }
                                if (i13 != 0) {
                                    iM11772a = FabPosition.INSTANCE.m11772a();
                                } else {
                                    iM11772a = i3;
                                }
                                if ((i5 & 64) != 0) {
                                    i16 = i6 & (-3670017);
                                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                                } else {
                                    i16 = i6;
                                    background = j3;
                                }
                                if ((i5 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                }
                                if ((i5 & 256) != 0) {
                                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                    i16 &= -234881025;
                                } else {
                                    windowInsetsM12533a = windowInsets;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            i17 = (234881024 & i16) ^ 100663296;
                            if (i17 > 67108864) {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j5 = jM11247c;
                                if ((i16 & 100663296) != 67108864) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets19) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets19));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12538b(WindowInsets windowInsets19) {
                                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets19));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12538b((WindowInsets) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final int i2111111116 = iM11772a;
                            final Function2 function111111111111119 = function2M11324a;
                            final Function2 function1111111111111110 = function2M11326c;
                            final Function2 function1111111111111111 = function2M11327d;
                            final Function2 function1111111111111112 = function2M11325b;
                            int i2111111117 = i16 >> 12;
                            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12539b(Composer composer2, int i2111111118) {
                                    if ((i2111111118 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1979205334, i2111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m12535b(i2111111116, function111111111111119, function6, function1111111111111110, function1111111111111111, mutableWindowInsets, function1111111111111112, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12539b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i2111111117 & 896) | 12582912 | (i2111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            j6 = background;
                            function10 = function2M11325b;
                            function11 = function2M11326c;
                            function12 = function2M11327d;
                            windowInsets2 = windowInsetsM12533a;
                            j7 = j5;
                            function7 = function2M11324a;
                            modifier3 = modifier2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier110 = modifier3;
                            final Function2 function216 = function7;
                            final int i2111111118 = iM11772a;
                            final long j11110 = j6;
                            final long j11111 = j7;
                            final WindowInsets windowInsets19 = windowInsets2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12540b(Composer composer2, int i2111111119) {
                                    ScaffoldKt.m12534a(modifier110, function216, function10, function11, function12, i2111111118, j11110, j11111, windowInsets19, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12540b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets110) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets110));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets110) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets110));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i2111111119 = iM11772a;
                        final Function2 function1111111111111113 = function2M11324a;
                        final Function2 function1111111111111114 = function2M11326c;
                        final Function2 function1111111111111115 = function2M11327d;
                        final Function2 function1111111111111116 = function2M11325b;
                        int i21111111110 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111111) {
                                if ((i21111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i2111111119, function1111111111111113, function6, function1111111111111114, function1111111111111115, mutableWindowInsets, function1111111111111116, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111110 & 896) | 12582912 | (i21111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets110) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets110));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets110) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets110));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111111111 = iM11772a;
                        final Function2 function1111111111111117 = function2M11324a;
                        final Function2 function1111111111111118 = function2M11326c;
                        final Function2 function1111111111111119 = function2M11327d;
                        final Function2 function11111111111111110 = function2M11325b;
                        int i21111111112 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111113) {
                                if ((i21111111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111111111, function1111111111111117, function6, function1111111111111118, function1111111111111119, mutableWindowInsets, function11111111111111110, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111112 & 896) | 12582912 | (i21111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier111 = modifier3;
                        final Function2 function217 = function7;
                        final int i21111111113 = iM11772a;
                        final long j11112 = j6;
                        final long j11113 = j7;
                        final WindowInsets windowInsets110 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21111111114) {
                                ScaffoldKt.m12534a(modifier111, function217, function10, function11, function12, i21111111113, j11112, j11113, windowInsets110, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                function9 = function5;
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets111) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets111));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets111) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets111));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111111114 = iM11772a;
                        final Function2 function11111111111111111 = function2M11324a;
                        final Function2 function11111111111111112 = function2M11326c;
                        final Function2 function11111111111111113 = function2M11327d;
                        final Function2 function11111111111111114 = function2M11325b;
                        int i21111111115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111116) {
                                if ((i21111111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111111114, function11111111111111111, function6, function11111111111111112, function11111111111111113, mutableWindowInsets, function11111111111111114, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111115 & 896) | 12582912 | (i21111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets111) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets111));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets111) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets111));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111111116 = iM11772a;
                        final Function2 function11111111111111115 = function2M11324a;
                        final Function2 function11111111111111116 = function2M11326c;
                        final Function2 function11111111111111117 = function2M11327d;
                        final Function2 function11111111111111118 = function2M11325b;
                        int i21111111117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111118) {
                                if ((i21111111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111111116, function11111111111111115, function6, function11111111111111116, function11111111111111117, mutableWindowInsets, function11111111111111118, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111117 & 896) | 12582912 | (i21111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier112 = modifier3;
                        final Function2 function218 = function7;
                        final int i21111111118 = iM11772a;
                        final long j11114 = j6;
                        final long j11115 = j7;
                        final WindowInsets windowInsets111 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21111111119) {
                                ScaffoldKt.m12534a(modifier112, function218, function10, function11, function12, i21111111118, j11114, j11115, windowInsets111, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets112) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets112));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets112) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets112));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i21111111119 = iM11772a;
                    final Function2 function11111111111111119 = function2M11324a;
                    final Function2 function111111111111111110 = function2M11326c;
                    final Function2 function111111111111111111 = function2M11327d;
                    final Function2 function111111111111111112 = function2M11325b;
                    int i211111111110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111111) {
                            if ((i211111111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i21111111119, function11111111111111119, function6, function111111111111111110, function111111111111111111, mutableWindowInsets, function111111111111111112, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111110 & 896) | 12582912 | (i211111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets112) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets112));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets112) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets112));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111111 = iM11772a;
                    final Function2 function111111111111111113 = function2M11324a;
                    final Function2 function111111111111111114 = function2M11326c;
                    final Function2 function111111111111111115 = function2M11327d;
                    final Function2 function111111111111111116 = function2M11325b;
                    int i211111111112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111113) {
                            if ((i211111111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111111, function111111111111111113, function6, function111111111111111114, function111111111111111115, mutableWindowInsets, function111111111111111116, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111112 & 896) | 12582912 | (i211111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier113 = modifier3;
                    final Function2 function219 = function7;
                    final int i211111111113 = iM11772a;
                    final long j11116 = j6;
                    final long j11117 = j7;
                    final WindowInsets windowInsets112 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211111111114) {
                            ScaffoldKt.m12534a(modifier113, function219, function10, function11, function12, i211111111113, j11116, j11117, windowInsets112, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    function9 = function5;
                    if (composerMo14944y.mo14911N(function9)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets113) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets113));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets113) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets113));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i211111111114 = iM11772a;
                        final Function2 function111111111111111117 = function2M11324a;
                        final Function2 function111111111111111118 = function2M11326c;
                        final Function2 function111111111111111119 = function2M11327d;
                        final Function2 function1111111111111111110 = function2M11325b;
                        int i211111111115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i211111111116) {
                                if ((i211111111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i211111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i211111111114, function111111111111111117, function6, function111111111111111118, function111111111111111119, mutableWindowInsets, function1111111111111111110, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i211111111115 & 896) | 12582912 | (i211111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets113) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets113));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets113) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets113));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i211111111116 = iM11772a;
                        final Function2 function1111111111111111111 = function2M11324a;
                        final Function2 function1111111111111111112 = function2M11326c;
                        final Function2 function1111111111111111113 = function2M11327d;
                        final Function2 function1111111111111111114 = function2M11325b;
                        int i211111111117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i211111111118) {
                                if ((i211111111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i211111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i211111111116, function1111111111111111111, function6, function1111111111111111112, function1111111111111111113, mutableWindowInsets, function1111111111111111114, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i211111111117 & 896) | 12582912 | (i211111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier114 = modifier3;
                        final Function2 function2110 = function7;
                        final int i211111111118 = iM11772a;
                        final long j11118 = j6;
                        final long j11119 = j7;
                        final WindowInsets windowInsets113 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i211111111119) {
                                ScaffoldKt.m12534a(modifier114, function2110, function10, function11, function12, i211111111118, j11118, j11119, windowInsets113, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets114) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets114));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets114) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets114));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111119 = iM11772a;
                    final Function2 function1111111111111111115 = function2M11324a;
                    final Function2 function1111111111111111116 = function2M11326c;
                    final Function2 function1111111111111111117 = function2M11327d;
                    final Function2 function1111111111111111118 = function2M11325b;
                    int i2111111111110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111111) {
                            if ((i2111111111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111119, function1111111111111111115, function6, function1111111111111111116, function1111111111111111117, mutableWindowInsets, function1111111111111111118, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111110 & 896) | 12582912 | (i2111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets114) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets114));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets114) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets114));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111111111111 = iM11772a;
                    final Function2 function1111111111111111119 = function2M11324a;
                    final Function2 function11111111111111111110 = function2M11326c;
                    final Function2 function11111111111111111111 = function2M11327d;
                    final Function2 function11111111111111111112 = function2M11325b;
                    int i2111111111112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111113) {
                            if ((i2111111111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111111111111, function1111111111111111119, function6, function11111111111111111110, function11111111111111111111, mutableWindowInsets, function11111111111111111112, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111112 & 896) | 12582912 | (i2111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier115 = modifier3;
                    final Function2 function2111 = function7;
                    final int i2111111111113 = iM11772a;
                    final long j111110 = j6;
                    final long j111111 = j7;
                    final WindowInsets windowInsets114 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i2111111111114) {
                            ScaffoldKt.m12534a(modifier115, function2111, function10, function11, function12, i2111111111113, j111110, j111111, windowInsets114, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            function9 = function5;
            i13 = i5 & 32;
            if (i13 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i6 |= i14;
            }
            if ((i4 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i6 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                jM11247c = j4;
                if ((i5 & 128) == 0) {
                    i18 = 4194304;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            } else {
                jM11247c = j4;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i5 & 512) != 0) {
                if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i15 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i15 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i15;
                }
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets115) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets115));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets115) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets115));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111111111114 = iM11772a;
                    final Function2 function11111111111111111113 = function2M11324a;
                    final Function2 function11111111111111111114 = function2M11326c;
                    final Function2 function11111111111111111115 = function2M11327d;
                    final Function2 function11111111111111111116 = function2M11325b;
                    int i2111111111115 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111116) {
                            if ((i2111111111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111111111114, function11111111111111111113, function6, function11111111111111111114, function11111111111111111115, mutableWindowInsets, function11111111111111111116, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111115 & 896) | 12582912 | (i2111111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets115) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets115));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets115) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets115));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111111111116 = iM11772a;
                    final Function2 function11111111111111111117 = function2M11324a;
                    final Function2 function11111111111111111118 = function2M11326c;
                    final Function2 function11111111111111111119 = function2M11327d;
                    final Function2 function111111111111111111110 = function2M11325b;
                    int i2111111111117 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111118) {
                            if ((i2111111111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111111111116, function11111111111111111117, function6, function11111111111111111118, function11111111111111111119, mutableWindowInsets, function111111111111111111110, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111117 & 896) | 12582912 | (i2111111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier116 = modifier3;
                    final Function2 function2112 = function7;
                    final int i2111111111118 = iM11772a;
                    final long j111112 = j6;
                    final long j111113 = j7;
                    final WindowInsets windowInsets115 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i2111111111119) {
                            ScaffoldKt.m12534a(modifier116, function2112, function10, function11, function12, i2111111111118, j111112, j111113, windowInsets115, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i6 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets116) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets116));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets116) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets116));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i2111111111119 = iM11772a;
                final Function2 function111111111111111111111 = function2M11324a;
                final Function2 function111111111111111111112 = function2M11326c;
                final Function2 function111111111111111111113 = function2M11327d;
                final Function2 function111111111111111111114 = function2M11325b;
                int i21111111111110 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111111) {
                        if ((i21111111111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i2111111111119, function111111111111111111111, function6, function111111111111111111112, function111111111111111111113, mutableWindowInsets, function111111111111111111114, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111110 & 896) | 12582912 | (i21111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets116) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets116));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets116) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets116));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i21111111111111 = iM11772a;
                final Function2 function111111111111111111115 = function2M11324a;
                final Function2 function111111111111111111116 = function2M11326c;
                final Function2 function111111111111111111117 = function2M11327d;
                final Function2 function111111111111111111118 = function2M11325b;
                int i21111111111112 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111113) {
                        if ((i21111111111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i21111111111111, function111111111111111111115, function6, function111111111111111111116, function111111111111111111117, mutableWindowInsets, function111111111111111111118, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111112 & 896) | 12582912 | (i21111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier117 = modifier3;
                final Function2 function2113 = function7;
                final int i21111111111113 = iM11772a;
                final long j111114 = j6;
                final long j111115 = j7;
                final WindowInsets windowInsets116 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12540b(Composer composer2, int i21111111111114) {
                        ScaffoldKt.m12534a(modifier117, function2113, function10, function11, function12, i21111111111113, j111114, j111115, windowInsets116, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        function8 = function3;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = C13781a.f101803n;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    function9 = function5;
                    if (composerMo14944y.mo14911N(function9)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i6 |= i14;
                }
                if ((i4 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i6 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    jM11247c = j4;
                    if ((i5 & 128) == 0) {
                        i18 = 4194304;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i5 & 512) != 0) {
                    if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i15 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i15 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i15;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets117) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets117));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets117) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets117));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111111111114 = iM11772a;
                        final Function2 function111111111111111111119 = function2M11324a;
                        final Function2 function1111111111111111111110 = function2M11326c;
                        final Function2 function1111111111111111111111 = function2M11327d;
                        final Function2 function1111111111111111111112 = function2M11325b;
                        int i21111111111115 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111111116) {
                                if ((i21111111111116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111111111114, function111111111111111111119, function6, function1111111111111111111110, function1111111111111111111111, mutableWindowInsets, function1111111111111111111112, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111111115 & 896) | 12582912 | (i21111111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i21 != 0) {
                                function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                            } else {
                                function2M11324a = function7;
                            }
                            if (i7 != 0) {
                                function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                            } else {
                                function2M11325b = function8;
                            }
                            if (i9 != 0) {
                                function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                            } else {
                                function2M11326c = function4;
                            }
                            if (i11 != 0) {
                                function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                            } else {
                                function2M11327d = function9;
                            }
                            if (i13 != 0) {
                                iM11772a = FabPosition.INSTANCE.m11772a();
                            } else {
                                iM11772a = i3;
                            }
                            if ((i5 & 64) != 0) {
                                i16 = i6 & (-3670017);
                                background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                            } else {
                                i16 = i6;
                                background = j3;
                            }
                            if ((i5 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                                i16 &= -29360129;
                            }
                            if ((i5 & 256) != 0) {
                                windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                                i16 &= -234881025;
                            } else {
                                windowInsetsM12533a = windowInsets;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        i17 = (234881024 & i16) ^ 100663296;
                        if (i17 > 67108864) {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            j5 = jM11247c;
                            if ((i16 & 100663296) != 67108864) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                        zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets117) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets117));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12538b(WindowInsets windowInsets117) {
                                    mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets117));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12538b((WindowInsets) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final int i21111111111116 = iM11772a;
                        final Function2 function1111111111111111111113 = function2M11324a;
                        final Function2 function1111111111111111111114 = function2M11326c;
                        final Function2 function1111111111111111111115 = function2M11327d;
                        final Function2 function1111111111111111111116 = function2M11325b;
                        int i21111111111117 = i16 >> 12;
                        SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12539b(Composer composer2, int i21111111111118) {
                                if ((i21111111111118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1979205334, i21111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m12535b(i21111111111116, function1111111111111111111113, function6, function1111111111111111111114, function1111111111111111111115, mutableWindowInsets, function1111111111111111111116, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12539b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i21111111111117 & 896) | 12582912 | (i21111111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        j6 = background;
                        function10 = function2M11325b;
                        function11 = function2M11326c;
                        function12 = function2M11327d;
                        windowInsets2 = windowInsetsM12533a;
                        j7 = j5;
                        function7 = function2M11324a;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier118 = modifier3;
                        final Function2 function2114 = function7;
                        final int i21111111111118 = iM11772a;
                        final long j111116 = j6;
                        final long j111117 = j7;
                        final WindowInsets windowInsets117 = windowInsets2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12540b(Composer composer2, int i21111111111119) {
                                ScaffoldKt.m12534a(modifier118, function2114, function10, function11, function12, i21111111111118, j111116, j111117, windowInsets117, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12540b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets118) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets118));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets118) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets118));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i21111111111119 = iM11772a;
                    final Function2 function1111111111111111111117 = function2M11324a;
                    final Function2 function1111111111111111111118 = function2M11326c;
                    final Function2 function1111111111111111111119 = function2M11327d;
                    final Function2 function11111111111111111111110 = function2M11325b;
                    int i211111111111110 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111111111) {
                            if ((i211111111111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i21111111111119, function1111111111111111111117, function6, function1111111111111111111118, function1111111111111111111119, mutableWindowInsets, function11111111111111111111110, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111111110 & 896) | 12582912 | (i211111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets118) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets118));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets118) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets118));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111111111 = iM11772a;
                    final Function2 function11111111111111111111111 = function2M11324a;
                    final Function2 function11111111111111111111112 = function2M11326c;
                    final Function2 function11111111111111111111113 = function2M11327d;
                    final Function2 function11111111111111111111114 = function2M11325b;
                    int i211111111111112 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111111113) {
                            if ((i211111111111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111111111, function11111111111111111111111, function6, function11111111111111111111112, function11111111111111111111113, mutableWindowInsets, function11111111111111111111114, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111111112 & 896) | 12582912 | (i211111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier119 = modifier3;
                    final Function2 function2115 = function7;
                    final int i211111111111113 = iM11772a;
                    final long j111118 = j6;
                    final long j111119 = j7;
                    final WindowInsets windowInsets118 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211111111111114) {
                            ScaffoldKt.m12534a(modifier119, function2115, function10, function11, function12, i211111111111113, j111118, j111119, windowInsets118, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            function9 = function5;
            i13 = i5 & 32;
            if (i13 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i6 |= i14;
            }
            if ((i4 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i6 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                jM11247c = j4;
                if ((i5 & 128) == 0) {
                    i18 = 4194304;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            } else {
                jM11247c = j4;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i5 & 512) != 0) {
                if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i15 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i15 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i15;
                }
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets119) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets119));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets119) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets119));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111111114 = iM11772a;
                    final Function2 function11111111111111111111115 = function2M11324a;
                    final Function2 function11111111111111111111116 = function2M11326c;
                    final Function2 function11111111111111111111117 = function2M11327d;
                    final Function2 function11111111111111111111118 = function2M11325b;
                    int i211111111111115 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111111116) {
                            if ((i211111111111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111111114, function11111111111111111111115, function6, function11111111111111111111116, function11111111111111111111117, mutableWindowInsets, function11111111111111111111118, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111111115 & 896) | 12582912 | (i211111111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets119) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets119));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets119) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets119));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i211111111111116 = iM11772a;
                    final Function2 function11111111111111111111119 = function2M11324a;
                    final Function2 function111111111111111111111110 = function2M11326c;
                    final Function2 function111111111111111111111111 = function2M11327d;
                    final Function2 function111111111111111111111112 = function2M11325b;
                    int i211111111111117 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i211111111111118) {
                            if ((i211111111111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i211111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i211111111111116, function11111111111111111111119, function6, function111111111111111111111110, function111111111111111111111111, mutableWindowInsets, function111111111111111111111112, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i211111111111117 & 896) | 12582912 | (i211111111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1110 = modifier3;
                    final Function2 function2116 = function7;
                    final int i211111111111118 = iM11772a;
                    final long j1111110 = j6;
                    final long j1111111 = j7;
                    final WindowInsets windowInsets119 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i211111111111119) {
                            ScaffoldKt.m12534a(modifier1110, function2116, function10, function11, function12, i211111111111118, j1111110, j1111111, windowInsets119, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i6 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1110) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1110));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1110) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1110));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i211111111111119 = iM11772a;
                final Function2 function111111111111111111111113 = function2M11324a;
                final Function2 function111111111111111111111114 = function2M11326c;
                final Function2 function111111111111111111111115 = function2M11327d;
                final Function2 function111111111111111111111116 = function2M11325b;
                int i2111111111111110 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i2111111111111111) {
                        if ((i2111111111111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i2111111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i211111111111119, function111111111111111111111113, function6, function111111111111111111111114, function111111111111111111111115, mutableWindowInsets, function111111111111111111111116, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111111111111110 & 896) | 12582912 | (i2111111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1110) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1110));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1110) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1110));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i2111111111111111 = iM11772a;
                final Function2 function111111111111111111111117 = function2M11324a;
                final Function2 function111111111111111111111118 = function2M11326c;
                final Function2 function111111111111111111111119 = function2M11327d;
                final Function2 function1111111111111111111111110 = function2M11325b;
                int i2111111111111112 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i2111111111111113) {
                        if ((i2111111111111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i2111111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i2111111111111111, function111111111111111111111117, function6, function111111111111111111111118, function111111111111111111111119, mutableWindowInsets, function1111111111111111111111110, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111111111111112 & 896) | 12582912 | (i2111111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1111 = modifier3;
                final Function2 function2117 = function7;
                final int i2111111111111113 = iM11772a;
                final long j1111112 = j6;
                final long j1111113 = j7;
                final WindowInsets windowInsets1110 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12540b(Composer composer2, int i2111111111111114) {
                        ScaffoldKt.m12534a(modifier1111, function2117, function10, function11, function12, i2111111111111113, j1111112, j1111113, windowInsets1110, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i4 & 24576) == 0) {
                function9 = function5;
                if (composerMo14944y.mo14911N(function9)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i12 = Segment.SIZE;
                }
                i6 |= i12;
            }
            i13 = i5 & 32;
            if (i13 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i6 |= i14;
            }
            if ((i4 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i6 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                jM11247c = j4;
                if ((i5 & 128) == 0) {
                    i18 = 4194304;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            } else {
                jM11247c = j4;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i5 & 512) != 0) {
                if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i15 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i15 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i15;
                }
                if ((i6 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets1111) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1111));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets1111) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1111));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111111111111114 = iM11772a;
                    final Function2 function1111111111111111111111111 = function2M11324a;
                    final Function2 function1111111111111111111111112 = function2M11326c;
                    final Function2 function1111111111111111111111113 = function2M11327d;
                    final Function2 function1111111111111111111111114 = function2M11325b;
                    int i2111111111111115 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111111116) {
                            if ((i2111111111111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111111111111114, function1111111111111111111111111, function6, function1111111111111111111111112, function1111111111111111111111113, mutableWindowInsets, function1111111111111111111111114, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111111115 & 896) | 12582912 | (i2111111111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i21 != 0) {
                            function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                        } else {
                            function2M11324a = function7;
                        }
                        if (i7 != 0) {
                            function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                        } else {
                            function2M11325b = function8;
                        }
                        if (i9 != 0) {
                            function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                        } else {
                            function2M11326c = function4;
                        }
                        if (i11 != 0) {
                            function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                        } else {
                            function2M11327d = function9;
                        }
                        if (i13 != 0) {
                            iM11772a = FabPosition.INSTANCE.m11772a();
                        } else {
                            iM11772a = i3;
                        }
                        if ((i5 & 64) != 0) {
                            i16 = i6 & (-3670017);
                            background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                        } else {
                            i16 = i6;
                            background = j3;
                        }
                        if ((i5 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                            i16 &= -29360129;
                        }
                        if ((i5 & 256) != 0) {
                            windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                            i16 &= -234881025;
                        } else {
                            windowInsetsM12533a = windowInsets;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    i17 = (234881024 & i16) ^ 100663296;
                    if (i17 > 67108864) {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        j5 = jM11247c;
                        if ((i16 & 100663296) != 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                    zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets1111) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1111));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12538b(WindowInsets windowInsets1111) {
                                mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1111));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12538b((WindowInsets) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final int i2111111111111116 = iM11772a;
                    final Function2 function1111111111111111111111115 = function2M11324a;
                    final Function2 function1111111111111111111111116 = function2M11326c;
                    final Function2 function1111111111111111111111117 = function2M11327d;
                    final Function2 function1111111111111111111111118 = function2M11325b;
                    int i2111111111111117 = i16 >> 12;
                    SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12539b(Composer composer2, int i2111111111111118) {
                            if ((i2111111111111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1979205334, i2111111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m12535b(i2111111111111116, function1111111111111111111111115, function6, function1111111111111111111111116, function1111111111111111111111117, mutableWindowInsets, function1111111111111111111111118, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12539b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2111111111111117 & 896) | 12582912 | (i2111111111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j6 = background;
                    function10 = function2M11325b;
                    function11 = function2M11326c;
                    function12 = function2M11327d;
                    windowInsets2 = windowInsetsM12533a;
                    j7 = j5;
                    function7 = function2M11324a;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1112 = modifier3;
                    final Function2 function2118 = function7;
                    final int i2111111111111118 = iM11772a;
                    final long j1111114 = j6;
                    final long j1111115 = j7;
                    final WindowInsets windowInsets1111 = windowInsets2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12540b(Composer composer2, int i2111111111111119) {
                            ScaffoldKt.m12534a(modifier1112, function2118, function10, function11, function12, i2111111111111118, j1111114, j1111115, windowInsets1111, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12540b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i6 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1112) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1112));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1112) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1112));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i2111111111111119 = iM11772a;
                final Function2 function1111111111111111111111119 = function2M11324a;
                final Function2 function11111111111111111111111110 = function2M11326c;
                final Function2 function11111111111111111111111111 = function2M11327d;
                final Function2 function11111111111111111111111112 = function2M11325b;
                int i21111111111111110 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111111111) {
                        if ((i21111111111111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i2111111111111119, function1111111111111111111111119, function6, function11111111111111111111111110, function11111111111111111111111111, mutableWindowInsets, function11111111111111111111111112, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111111110 & 896) | 12582912 | (i21111111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1112) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1112));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1112) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1112));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i21111111111111111 = iM11772a;
                final Function2 function11111111111111111111111113 = function2M11324a;
                final Function2 function11111111111111111111111114 = function2M11326c;
                final Function2 function11111111111111111111111115 = function2M11327d;
                final Function2 function11111111111111111111111116 = function2M11325b;
                int i21111111111111112 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111111113) {
                        if ((i21111111111111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i21111111111111111, function11111111111111111111111113, function6, function11111111111111111111111114, function11111111111111111111111115, mutableWindowInsets, function11111111111111111111111116, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111111112 & 896) | 12582912 | (i21111111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1113 = modifier3;
                final Function2 function2119 = function7;
                final int i21111111111111113 = iM11772a;
                final long j1111116 = j6;
                final long j1111117 = j7;
                final WindowInsets windowInsets1112 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12540b(Composer composer2, int i21111111111111114) {
                        ScaffoldKt.m12534a(modifier1113, function2119, function10, function11, function12, i21111111111111113, j1111116, j1111117, windowInsets1112, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        function9 = function5;
        i13 = i5 & 32;
        if (i13 != 0) {
            i6 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14940u(i3)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i6 |= i14;
        }
        if ((i4 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i19 = 524288;
            } else {
                i19 = 524288;
            }
            i6 |= i19;
        }
        if ((i4 & 12582912) == 0) {
            jM11247c = j4;
            if ((i5 & 128) == 0) {
                i18 = 4194304;
            } else {
                i18 = 4194304;
            }
            i6 |= i18;
        } else {
            jM11247c = j4;
        }
        if ((i4 & 100663296) != 0) {
            i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 33554432 : 67108864;
        }
        if ((i5 & 512) != 0) {
            if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i15 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i15 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i15;
            }
            if ((i6 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1113) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1113));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1113) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1113));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i21111111111111114 = iM11772a;
                final Function2 function11111111111111111111111117 = function2M11324a;
                final Function2 function11111111111111111111111118 = function2M11326c;
                final Function2 function11111111111111111111111119 = function2M11327d;
                final Function2 function111111111111111111111111110 = function2M11325b;
                int i21111111111111115 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111111116) {
                        if ((i21111111111111116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i21111111111111114, function11111111111111111111111117, function6, function11111111111111111111111118, function11111111111111111111111119, mutableWindowInsets, function111111111111111111111111110, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111111115 & 896) | 12582912 | (i21111111111111115 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i21 != 0) {
                        function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                    } else {
                        function2M11324a = function7;
                    }
                    if (i7 != 0) {
                        function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                    } else {
                        function2M11325b = function8;
                    }
                    if (i9 != 0) {
                        function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                    } else {
                        function2M11326c = function4;
                    }
                    if (i11 != 0) {
                        function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                    } else {
                        function2M11327d = function9;
                    }
                    if (i13 != 0) {
                        iM11772a = FabPosition.INSTANCE.m11772a();
                    } else {
                        iM11772a = i3;
                    }
                    if ((i5 & 64) != 0) {
                        i16 = i6 & (-3670017);
                        background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                    } else {
                        i16 = i6;
                        background = j3;
                    }
                    if ((i5 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                        i16 &= -29360129;
                    }
                    if ((i5 & 256) != 0) {
                        windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                        i16 &= -234881025;
                    } else {
                        windowInsetsM12533a = windowInsets;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                i17 = (234881024 & i16) ^ 100663296;
                if (i17 > 67108864) {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    j5 = jM11247c;
                    if ((i16 & 100663296) != 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableWindowInsets = (MutableWindowInsets) objMo14909L;
                zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1113) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1113));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12538b(WindowInsets windowInsets1113) {
                            mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1113));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12538b((WindowInsets) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final int i21111111111111116 = iM11772a;
                final Function2 function111111111111111111111111111 = function2M11324a;
                final Function2 function111111111111111111111111112 = function2M11326c;
                final Function2 function111111111111111111111111113 = function2M11327d;
                final Function2 function111111111111111111111111114 = function2M11325b;
                int i21111111111111117 = i16 >> 12;
                SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12539b(Composer composer2, int i21111111111111118) {
                        if ((i21111111111111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1979205334, i21111111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m12535b(i21111111111111116, function111111111111111111111111111, function6, function111111111111111111111111112, function111111111111111111111111113, mutableWindowInsets, function111111111111111111111111114, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12539b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21111111111111117 & 896) | 12582912 | (i21111111111111117 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j6 = background;
                function10 = function2M11325b;
                function11 = function2M11326c;
                function12 = function2M11327d;
                windowInsets2 = windowInsetsM12533a;
                j7 = j5;
                function7 = function2M11324a;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1114 = modifier3;
                final Function2 function21110 = function7;
                final int i21111111111111118 = iM11772a;
                final long j1111118 = j6;
                final long j1111119 = j7;
                final WindowInsets windowInsets1113 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12540b(Composer composer2, int i21111111111111119) {
                        ScaffoldKt.m12534a(modifier1114, function21110, function10, function11, function12, i21111111111111118, j1111118, j1111119, windowInsets1113, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= DriveFile.MODE_READ_WRITE;
        if ((i6 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i21 != 0) {
                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                } else {
                    function2M11324a = function7;
                }
                if (i7 != 0) {
                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                } else {
                    function2M11325b = function8;
                }
                if (i9 != 0) {
                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                } else {
                    function2M11326c = function4;
                }
                if (i11 != 0) {
                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                } else {
                    function2M11327d = function9;
                }
                if (i13 != 0) {
                    iM11772a = FabPosition.INSTANCE.m11772a();
                } else {
                    iM11772a = i3;
                }
                if ((i5 & 64) != 0) {
                    i16 = i6 & (-3670017);
                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                } else {
                    i16 = i6;
                    background = j3;
                }
                if ((i5 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                    i16 &= -29360129;
                }
                if ((i5 & 256) != 0) {
                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                    i16 &= -234881025;
                } else {
                    windowInsetsM12533a = windowInsets;
                }
            } else {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i21 != 0) {
                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                } else {
                    function2M11324a = function7;
                }
                if (i7 != 0) {
                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                } else {
                    function2M11325b = function8;
                }
                if (i9 != 0) {
                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                } else {
                    function2M11326c = function4;
                }
                if (i11 != 0) {
                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                } else {
                    function2M11327d = function9;
                }
                if (i13 != 0) {
                    iM11772a = FabPosition.INSTANCE.m11772a();
                } else {
                    iM11772a = i3;
                }
                if ((i5 & 64) != 0) {
                    i16 = i6 & (-3670017);
                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                } else {
                    i16 = i6;
                    background = j3;
                }
                if ((i5 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                    i16 &= -29360129;
                }
                if ((i5 & 256) != 0) {
                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                    i16 &= -234881025;
                } else {
                    windowInsetsM12533a = windowInsets;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
            }
            i17 = (234881024 & i16) ^ 100663296;
            if (i17 > 67108864) {
                j5 = jM11247c;
                if ((i16 & 100663296) != 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                j5 = jM11247c;
                if ((i16 & 100663296) != 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12538b(WindowInsets windowInsets1114) {
                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1114));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12538b((WindowInsets) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12538b(WindowInsets windowInsets1114) {
                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1114));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12538b((WindowInsets) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final int i21111111111111119 = iM11772a;
            final Function2 function111111111111111111111111115 = function2M11324a;
            final Function2 function111111111111111111111111116 = function2M11326c;
            final Function2 function111111111111111111111111117 = function2M11327d;
            final Function2 function111111111111111111111111118 = function2M11325b;
            int i211111111111111110 = i16 >> 12;
            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12539b(Composer composer2, int i211111111111111111) {
                    if ((i211111111111111111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1979205334, i211111111111111111, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                    }
                    ScaffoldKt.m12535b(i21111111111111119, function111111111111111111111111115, function6, function111111111111111111111111116, function111111111111111111111111117, mutableWindowInsets, function111111111111111111111111118, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12539b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i211111111111111110 & 896) | 12582912 | (i211111111111111110 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j6 = background;
            function10 = function2M11325b;
            function11 = function2M11326c;
            function12 = function2M11327d;
            windowInsets2 = windowInsetsM12533a;
            j7 = j5;
            function7 = function2M11324a;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i21 != 0) {
                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                } else {
                    function2M11324a = function7;
                }
                if (i7 != 0) {
                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                } else {
                    function2M11325b = function8;
                }
                if (i9 != 0) {
                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                } else {
                    function2M11326c = function4;
                }
                if (i11 != 0) {
                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                } else {
                    function2M11327d = function9;
                }
                if (i13 != 0) {
                    iM11772a = FabPosition.INSTANCE.m11772a();
                } else {
                    iM11772a = i3;
                }
                if ((i5 & 64) != 0) {
                    i16 = i6 & (-3670017);
                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                } else {
                    i16 = i6;
                    background = j3;
                }
                if ((i5 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                    i16 &= -29360129;
                }
                if ((i5 & 256) != 0) {
                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                    i16 &= -234881025;
                } else {
                    windowInsetsM12533a = windowInsets;
                }
            } else {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i21 != 0) {
                    function2M11324a = ComposableSingletons$ScaffoldKt.f17054a.m11324a();
                } else {
                    function2M11324a = function7;
                }
                if (i7 != 0) {
                    function2M11325b = ComposableSingletons$ScaffoldKt.f17054a.m11325b();
                } else {
                    function2M11325b = function8;
                }
                if (i9 != 0) {
                    function2M11326c = ComposableSingletons$ScaffoldKt.f17054a.m11326c();
                } else {
                    function2M11326c = function4;
                }
                if (i11 != 0) {
                    function2M11327d = ComposableSingletons$ScaffoldKt.f17054a.m11327d();
                } else {
                    function2M11327d = function9;
                }
                if (i13 != 0) {
                    iM11772a = FabPosition.INSTANCE.m11772a();
                } else {
                    iM11772a = i3;
                }
                if ((i5 & 64) != 0) {
                    i16 = i6 & (-3670017);
                    background = MaterialTheme.f18408a.m12007a(composerMo14944y, 6).getBackground();
                } else {
                    i16 = i6;
                    background = j3;
                }
                if ((i5 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(background, composerMo14944y, (i16 >> 18) & 14);
                    i16 &= -29360129;
                }
                if ((i5 & 256) != 0) {
                    windowInsetsM12533a = ScaffoldDefaults.f19719a.m12533a(composerMo14944y, 6);
                    i16 &= -234881025;
                } else {
                    windowInsetsM12533a = windowInsets;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1219521777, i16, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
            }
            i17 = (234881024 & i16) ^ 100663296;
            if (i17 > 67108864) {
                j5 = jM11247c;
                if ((i16 & 100663296) != 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                j5 = jM11247c;
                if ((i16 & 100663296) != 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new MutableWindowInsets(windowInsetsM12533a);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableWindowInsets = (MutableWindowInsets) objMo14909L;
            zMo14935p = composerMo14944y.mo14935p(mutableWindowInsets) | ((i17 <= 67108864 && composerMo14944y.mo14935p(windowInsetsM12533a)) || (100663296 & i16) == 67108864);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12538b(WindowInsets windowInsets1114) {
                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1114));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12538b((WindowInsets) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12538b(WindowInsets windowInsets1114) {
                        mutableWindowInsets.m13845f(WindowInsetsKt.m5557g(windowInsetsM12533a, windowInsets1114));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12538b((WindowInsets) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final int i211111111111111111 = iM11772a;
            final Function2 function111111111111111111111111119 = function2M11324a;
            final Function2 function1111111111111111111111111110 = function2M11326c;
            final Function2 function1111111111111111111111111111 = function2M11327d;
            final Function2 function1111111111111111111111111112 = function2M11325b;
            int i211111111111111112 = i16 >> 12;
            SurfaceKt.m12940a(WindowInsetsPaddingKt.m5578c(modifier2, (Function1) objMo14909L2), null, background, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12539b(Composer composer2, int i211111111111111113) {
                    if ((i211111111111111113 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1979205334, i211111111111111113, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                    }
                    ScaffoldKt.m12535b(i211111111111111111, function111111111111111111111111119, function6, function1111111111111111111111111110, function1111111111111111111111111111, mutableWindowInsets, function1111111111111111111111111112, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12539b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i211111111111111112 & 896) | 12582912 | (i211111111111111112 & 7168), IronSourceConstants.FIRST_INSTANCE_RESULT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j6 = background;
            function10 = function2M11325b;
            function11 = function2M11326c;
            function12 = function2M11327d;
            windowInsets2 = windowInsetsM12533a;
            j7 = j5;
            function7 = function2M11324a;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier1115 = modifier3;
            final Function2 function21111 = function7;
            final int i211111111111111113 = iM11772a;
            final long j11111110 = j6;
            final long j11111111 = j7;
            final WindowInsets windowInsets1114 = windowInsets2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12540b(Composer composer2, int i211111111111111114) {
                    ScaffoldKt.m12534a(modifier1115, function21111, function10, function11, function12, i211111111111111113, j11111110, j11111111, windowInsets1114, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12540b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m12535b(final int i3, final Function2 function2, final Function3 function3, final Function2 function4, final Function2 function5, final WindowInsets windowInsets, final Function2 function6, Composer composer, final int i4) {
        int i5;
        int i6;
        Composer composerMo14944y = composer.mo14944y(-975511942);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function5) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerMo14944y.mo14935p(windowInsets) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14911N(function6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i5 & 599187) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-975511942, i5, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)");
            }
            boolean z2 = ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i5 & 7168) == 2048) | ((458752 & i5) == 131072) | ((57344 & i5) == 16384) | ((i5 & 14) == 4) | ((3670016 & i5) == 1048576) | ((i5 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                i6 = 1;
                objMo14909L = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final MeasureResult m12541b(final SubcomposeMeasureScope subcomposeMeasureScope, long j3) {
                        Object obj;
                        Object obj2;
                        Object obj3;
                        FabPlacement fabPlacement;
                        Object obj4;
                        Integer numValueOf;
                        int iIntValue;
                        int height;
                        int iMo4981c;
                        Object obj5;
                        Object obj6;
                        int iMo4391b1;
                        int iMo4391b2;
                        final int iM23518l = Constraints.m23518l(j3);
                        final int iM23517k = Constraints.m23517k(j3);
                        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
                        List listMo19733N0 = subcomposeMeasureScope.mo19733N0(ScaffoldLayoutContent.TopBar, function2);
                        final ArrayList arrayList = new ArrayList(listMo19733N0.size());
                        int size = listMo19733N0.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            arrayList.add(((Measurable) listMo19733N0.get(i7)).mo19637f0(jM23510d));
                        }
                        if (!arrayList.isEmpty()) {
                            obj = arrayList.get(0);
                            int height2 = ((Placeable) obj).getHeight();
                            int iP = CollectionsKt.m151044p(arrayList);
                            if (1 <= iP) {
                                int i8 = 1;
                                while (true) {
                                    Object obj7 = arrayList.get(i8);
                                    int height3 = ((Placeable) obj7).getHeight();
                                    if (height2 < height3) {
                                        obj = obj7;
                                        height2 = height3;
                                    }
                                    if (i8 == iP) {
                                        break;
                                    }
                                    i8++;
                                }
                            }
                        } else {
                            obj = null;
                        }
                        Placeable placeable = (Placeable) obj;
                        final int height4 = placeable != null ? placeable.getHeight() : 0;
                        List listMo19733N1 = subcomposeMeasureScope.mo19733N0(ScaffoldLayoutContent.Snackbar, function4);
                        WindowInsets windowInsets2 = windowInsets;
                        final ArrayList arrayList2 = new ArrayList(listMo19733N1.size());
                        int size2 = listMo19733N1.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            arrayList2.add(((Measurable) listMo19733N1.get(i9)).mo19637f0(ConstraintsKt.m23544o(jM23510d, (-windowInsets2.mo4982d(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets2.mo4980b(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets2.mo4981c(subcomposeMeasureScope))));
                        }
                        if (arrayList2.isEmpty()) {
                            obj2 = null;
                        } else {
                            obj2 = arrayList2.get(0);
                            int height5 = ((Placeable) obj2).getHeight();
                            int iP2 = CollectionsKt.m151044p(arrayList2);
                            if (1 <= iP2) {
                                Object obj8 = obj2;
                                int i10 = height5;
                                int i11 = 1;
                                while (true) {
                                    Object obj9 = arrayList2.get(i11);
                                    int height6 = ((Placeable) obj9).getHeight();
                                    if (i10 < height6) {
                                        obj8 = obj9;
                                        i10 = height6;
                                    }
                                    if (i11 == iP2) {
                                        break;
                                    }
                                    i11++;
                                }
                                obj2 = obj8;
                            }
                        }
                        Placeable placeable2 = (Placeable) obj2;
                        int height7 = placeable2 != null ? placeable2.getHeight() : 0;
                        if (arrayList2.isEmpty()) {
                            obj3 = null;
                        } else {
                            obj3 = arrayList2.get(0);
                            int width = ((Placeable) obj3).getWidth();
                            int iP3 = CollectionsKt.m151044p(arrayList2);
                            if (1 <= iP3) {
                                Object obj10 = obj3;
                                int i12 = width;
                                int i13 = 1;
                                while (true) {
                                    Object obj11 = arrayList2.get(i13);
                                    int width2 = ((Placeable) obj11).getWidth();
                                    if (i12 < width2) {
                                        obj10 = obj11;
                                        i12 = width2;
                                    }
                                    if (i13 == iP3) {
                                        break;
                                    }
                                    i13++;
                                }
                                obj3 = obj10;
                            }
                        }
                        Placeable placeable3 = (Placeable) obj3;
                        int width3 = placeable3 != null ? placeable3.getWidth() : 0;
                        List listMo19733N2 = subcomposeMeasureScope.mo19733N0(ScaffoldLayoutContent.Fab, function5);
                        WindowInsets windowInsets3 = windowInsets;
                        final ArrayList arrayList3 = new ArrayList(listMo19733N2.size());
                        int size3 = listMo19733N2.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            List list = listMo19733N2;
                            int i15 = size3;
                            WindowInsets windowInsets4 = windowInsets3;
                            Placeable placeableMo19637f0 = ((Measurable) listMo19733N2.get(i14)).mo19637f0(ConstraintsKt.m23544o(jM23510d, (-windowInsets3.mo4982d(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets3.mo4980b(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets3.mo4981c(subcomposeMeasureScope)));
                            if (placeableMo19637f0.getHeight() == 0 || placeableMo19637f0.getWidth() == 0) {
                                placeableMo19637f0 = null;
                            }
                            if (placeableMo19637f0 != null) {
                                arrayList3.add(placeableMo19637f0);
                            }
                            i14++;
                            windowInsets3 = windowInsets4;
                            listMo19733N2 = list;
                            size3 = i15;
                        }
                        if (arrayList3.isEmpty()) {
                            fabPlacement = null;
                        } else {
                            if (arrayList3.isEmpty()) {
                                obj5 = null;
                            } else {
                                obj5 = arrayList3.get(0);
                                int width4 = ((Placeable) obj5).getWidth();
                                int iP4 = CollectionsKt.m151044p(arrayList3);
                                if (1 <= iP4) {
                                    Object obj12 = obj5;
                                    int i16 = width4;
                                    int i17 = 1;
                                    while (true) {
                                        Object obj13 = arrayList3.get(i17);
                                        int width5 = ((Placeable) obj13).getWidth();
                                        if (i16 < width5) {
                                            obj12 = obj13;
                                            i16 = width5;
                                        }
                                        if (i17 == iP4) {
                                            break;
                                        }
                                        i17++;
                                    }
                                    obj5 = obj12;
                                }
                            }
                            Intrinsics.m151741g(obj5);
                            int width6 = ((Placeable) obj5).getWidth();
                            if (arrayList3.isEmpty()) {
                                obj6 = null;
                            } else {
                                obj6 = arrayList3.get(0);
                                int height8 = ((Placeable) obj6).getHeight();
                                int iP5 = CollectionsKt.m151044p(arrayList3);
                                if (1 <= iP5) {
                                    Object obj14 = obj6;
                                    int i18 = height8;
                                    int i19 = 1;
                                    while (true) {
                                        Object obj15 = arrayList3.get(i19);
                                        Object obj16 = obj14;
                                        int height9 = ((Placeable) obj15).getHeight();
                                        if (i18 < height9) {
                                            i18 = height9;
                                            obj14 = obj15;
                                        } else {
                                            obj14 = obj16;
                                        }
                                        if (i19 == iP5) {
                                            break;
                                        }
                                        i19++;
                                    }
                                    obj6 = obj14;
                                }
                            }
                            Intrinsics.m151741g(obj6);
                            int height10 = ((Placeable) obj6).getHeight();
                            int i20 = i3;
                            FabPosition.Companion companion = FabPosition.INSTANCE;
                            if (!FabPosition.m11768f(i20, companion.m11774c())) {
                                if (!(FabPosition.m11768f(i20, companion.m11772a()) ? true : FabPosition.m11768f(i20, companion.m11773b()))) {
                                    iMo4391b1 = (iM23518l - width6) / 2;
                                } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                    iMo4391b2 = subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                                    iMo4391b1 = (iM23518l - iMo4391b2) - width6;
                                } else {
                                    iMo4391b1 = subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                                }
                            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                iMo4391b1 = subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                            } else {
                                iMo4391b2 = subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                                iMo4391b1 = (iM23518l - iMo4391b2) - width6;
                            }
                            fabPlacement = new FabPlacement(iMo4391b1, width6, height10);
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                        final Function2 function7 = function6;
                        List listMo19733N3 = subcomposeMeasureScope.mo19733N0(scaffoldLayoutContent, ComposableLambdaKt.m16514c(-2146438447, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12544b(Composer composer2, int i21) {
                                if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2146438447, i21, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:209)");
                                }
                                function7.invoke(composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) {
                                m12544b((Composer) obj17, ((Number) obj18).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        final ArrayList arrayList4 = new ArrayList(listMo19733N3.size());
                        int size4 = listMo19733N3.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            arrayList4.add(((Measurable) listMo19733N3.get(i21)).mo19637f0(jM23510d));
                        }
                        if (!arrayList4.isEmpty()) {
                            obj4 = arrayList4.get(0);
                            int height11 = ((Placeable) obj4).getHeight();
                            int iP6 = CollectionsKt.m151044p(arrayList4);
                            if (1 <= iP6) {
                                int i22 = 1;
                                while (true) {
                                    Object obj17 = arrayList4.get(i22);
                                    int height12 = ((Placeable) obj17).getHeight();
                                    if (height11 < height12) {
                                        height11 = height12;
                                        obj4 = obj17;
                                    }
                                    if (i22 == iP6) {
                                        break;
                                    }
                                    i22++;
                                }
                            }
                        } else {
                            obj4 = null;
                        }
                        Placeable placeable4 = (Placeable) obj4;
                        Integer numValueOf2 = placeable4 != null ? Integer.valueOf(placeable4.getHeight()) : null;
                        if (fabPlacement != null) {
                            int i23 = i3;
                            WindowInsets windowInsets5 = windowInsets;
                            if (numValueOf2 == null || FabPosition.m11768f(i23, FabPosition.INSTANCE.m11773b())) {
                                height = fabPlacement.getHeight() + subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                                iMo4981c = windowInsets5.mo4981c(subcomposeMeasureScope);
                            } else {
                                height = numValueOf2.intValue() + fabPlacement.getHeight();
                                iMo4981c = subcomposeMeasureScope.mo4391b1(ScaffoldKt.f19720a);
                            }
                            numValueOf = Integer.valueOf(height + iMo4981c);
                        } else {
                            numValueOf = null;
                        }
                        if (height7 != 0) {
                            iIntValue = height7 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets.mo4981c(subcomposeMeasureScope));
                        } else {
                            iIntValue = 0;
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                        final WindowInsets windowInsets6 = windowInsets;
                        final Function3 function8 = function3;
                        final int i24 = width3;
                        final Integer num = numValueOf2;
                        List listMo19733N4 = subcomposeMeasureScope.mo19733N0(scaffoldLayoutContent2, ComposableLambdaKt.m16514c(-1213360416, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12543b(Composer composer2, int i25) {
                                Integer num2;
                                if ((i25 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1213360416, i25, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:238)");
                                }
                                PaddingValues paddingValuesM5556f = WindowInsetsKt.m5556f(windowInsets6, subcomposeMeasureScope);
                                function8.invoke(PaddingKt.m5386d(PaddingKt.m5389g(paddingValuesM5556f, subcomposeMeasureScope.getLayoutDirection()), arrayList.isEmpty() ? paddingValuesM5556f.getTop() : subcomposeMeasureScope.mo4394w(height4), PaddingKt.m5388f(paddingValuesM5556f, subcomposeMeasureScope.getLayoutDirection()), (arrayList4.isEmpty() || (num2 = num) == null) ? paddingValuesM5556f.getBottom() : subcomposeMeasureScope.mo4394w(num2.intValue())), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj18, Object obj19) {
                                m12543b((Composer) obj18, ((Number) obj19).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        final ArrayList arrayList5 = new ArrayList(listMo19733N4.size());
                        int size5 = listMo19733N4.size();
                        for (int i25 = 0; i25 < size5; i25++) {
                            arrayList5.add(((Measurable) listMo19733N4.get(i25)).mo19637f0(jM23510d));
                        }
                        final WindowInsets windowInsets7 = windowInsets;
                        final FabPlacement fabPlacement2 = fabPlacement;
                        final int i26 = iIntValue;
                        final Integer num2 = numValueOf2;
                        final Integer num3 = numValueOf;
                        return AbstractC1627e.m19872b(subcomposeMeasureScope, iM23518l, iM23517k, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12542b(Placeable.PlacementScope placementScope) {
                                List list2 = arrayList5;
                                int size6 = list2.size();
                                for (int i27 = 0; i27 < size6; i27++) {
                                    Placeable.PlacementScope.m19798i(placementScope, (Placeable) list2.get(i27), 0, 0, 0.0f, 4, null);
                                }
                                List list3 = arrayList;
                                int size7 = list3.size();
                                for (int i28 = 0; i28 < size7; i28++) {
                                    Placeable.PlacementScope.m19798i(placementScope, (Placeable) list3.get(i28), 0, 0, 0.0f, 4, null);
                                }
                                List list4 = arrayList2;
                                int i29 = iM23518l;
                                int i30 = i24;
                                WindowInsets windowInsets8 = windowInsets7;
                                SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                int i31 = iM23517k;
                                int i32 = i26;
                                int size8 = list4.size();
                                for (int i33 = 0; i33 < size8; i33++) {
                                    Placeable.PlacementScope.m19798i(placementScope, (Placeable) list4.get(i33), ((i29 - i30) / 2) + windowInsets8.mo4982d(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection()), i31 - i32, 0.0f, 4, null);
                                }
                                List list5 = arrayList4;
                                int i34 = iM23517k;
                                Integer num4 = num2;
                                int size9 = list5.size();
                                for (int i35 = 0; i35 < size9; i35++) {
                                    Placeable.PlacementScope.m19798i(placementScope, (Placeable) list5.get(i35), 0, i34 - (num4 != null ? num4.intValue() : 0), 0.0f, 4, null);
                                }
                                FabPlacement fabPlacement3 = fabPlacement2;
                                if (fabPlacement3 != null) {
                                    List list6 = arrayList3;
                                    int i36 = iM23517k;
                                    Integer num5 = num3;
                                    int size10 = list6.size();
                                    for (int i37 = 0; i37 < size10; i37++) {
                                        Placeable placeable5 = (Placeable) list6.get(i37);
                                        int left = fabPlacement3.getLeft();
                                        Intrinsics.m151741g(num5);
                                        Placeable.PlacementScope.m19798i(placementScope, placeable5, left, i36 - num5.intValue(), 0.0f, 4, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj18) {
                                m12542b((Placeable.PlacementScope) obj18);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12541b((SubcomposeMeasureScope) obj, ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                i6 = 1;
            }
            SubcomposeLayoutKt.m19838a(null, (Function2) objMo14909L, composerMo14944y, 0, i6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12545b(Composer composer2, int i7) {
                    ScaffoldKt.m12535b(i3, function2, function3, function4, function5, windowInsets, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12545b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
