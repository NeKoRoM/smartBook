package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.window.AndroidDialog_androidKt;
import androidx.compose.p005ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aª\u0001\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0093\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/Composable;", "confirmButton", "Landroidx/compose/ui/Modifier;", "modifier", "dismissButton", "title", "text", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/ui/window/DialogProperties;", "properties", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "buttons", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidAlertDialog_androidKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0108  */
    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0113  */
    /* JADX WARN: Code duplicated, block: B:105:0x0119  */
    /* JADX WARN: Code duplicated, block: B:106:0x011c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0128  */
    /* JADX WARN: Code duplicated, block: B:114:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x014f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0178  */
    /* JADX WARN: Code duplicated, block: B:131:0x017b  */
    /* JADX WARN: Code duplicated, block: B:134:0x017f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0182  */
    /* JADX WARN: Code duplicated, block: B:139:0x0186  */
    /* JADX WARN: Code duplicated, block: B:142:0x018c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0199  */
    /* JADX WARN: Code duplicated, block: B:146:0x019e  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:161:0x0242  */
    /* JADX WARN: Code duplicated, block: B:165:0x0254  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0100  */
    /* JADX INFO: renamed from: a */
    public static final void m9107a(final Function0 function0, final Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Function2 function5, Shape shape, long j3, long j4, DialogProperties dialogProperties, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        final Function2 function6;
        int i7;
        int i8;
        Function2 function7;
        int i9;
        int i10;
        Function2 function8;
        int i11;
        Shape shape2;
        int i12;
        int i13;
        Modifier modifier3;
        Function2 function9;
        Shape medium;
        long jM9420n;
        long jM9434b;
        DialogProperties dialogProperties2;
        int i14;
        long j5;
        final Shape shape3;
        final long j6;
        final DialogProperties dialogProperties3;
        final Function2 function10;
        final Function2 function11;
        final long j7;
        final Function2 function12;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15;
        int i16;
        Composer composerMo14944y = composer.mo14944y(-606536823);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        int i17 = i4 & 4;
        if (i17 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function6 = function3;
                    if (composerMo14944y.mo14911N(function6)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        function7 = function4;
                        if (composerMo14944y.mo14911N(function7)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            function8 = function5;
                            if (composerMo14944y.mo14911N(function8)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                shape2 = shape;
                                int i18 = composerMo14944y.mo14935p(shape2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                                i5 |= i18;
                            } else {
                                shape2 = shape;
                            }
                            i5 |= i18;
                        } else {
                            shape2 = shape;
                        }
                        if ((i3 & 12582912) != 0) {
                            if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j3)) {
                                i16 = 4194304;
                            } else {
                                i16 = 8388608;
                            }
                            i5 |= i16;
                        }
                        if ((100663296 & i3) != 0) {
                            if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j4)) {
                                i15 = 33554432;
                            } else {
                                i15 = 67108864;
                            }
                            i5 |= i15;
                        }
                        i12 = i4 & 512;
                        if (i12 != 0) {
                            i5 |= DriveFile.MODE_READ_WRITE;
                        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(dialogProperties)) {
                                i13 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i13 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i13;
                        }
                        if ((306783379 & i5) == 306783378 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i6 != 0) {
                                    function6 = null;
                                }
                                if (i8 != 0) {
                                    function7 = null;
                                }
                                function9 = i10 == 0 ? function8 : null;
                                if ((i4 & 64) != 0) {
                                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                    i5 &= -3670017;
                                } else {
                                    medium = shape2;
                                }
                                if ((i4 & 128) != 0) {
                                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                    i5 &= -29360129;
                                } else {
                                    jM9420n = j3;
                                }
                                if ((i4 & 256) != 0) {
                                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                    i5 = (-234881025) & i5;
                                } else {
                                    jM9434b = j4;
                                }
                                if (i12 != 0) {
                                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties2 = dialogProperties;
                                }
                                i14 = i5;
                                j5 = jM9434b;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                }
                                dialogProperties2 = dialogProperties;
                                i14 = i5;
                                modifier3 = modifier2;
                                function9 = function8;
                                medium = shape2;
                                jM9420n = j3;
                                j5 = j4;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                            }
                            Function2 function13 = function6;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9109b(Composer composer2, int i19) {
                                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1849673151, i19, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                    }
                                    float f3 = 8;
                                    Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                    final Function2 function14 = function6;
                                    final Function2 function15 = function2;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
                                    if (!(composer2.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer2.mo14928i();
                                    if (composer2.mo14943x()) {
                                        composer2.mo14915R(function0M19969a);
                                    } else {
                                        composer2.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer2);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9110b(Composer composer3, int i20) {
                                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(1789213604, i20, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                            }
                                            Function2 function16 = function14;
                                            if (function16 == null) {
                                                composer3.mo14936q(-647993954);
                                            } else {
                                                composer3.mo14936q(1918759619);
                                                function16.invoke(composer3, 0);
                                            }
                                            composer3.mo14933n();
                                            function15.invoke(composer3, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9110b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, 438);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9109b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            int i19 = (i14 & 14) | 48 | (i14 & 896);
                            int i20 = i14 >> 3;
                            m9108b(function0, composableLambdaM16516e, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i19 | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (29360128 & i20) | (i20 & 234881024), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            shape3 = medium;
                            j6 = jM9420n;
                            dialogProperties3 = dialogProperties2;
                            function10 = function9;
                            function11 = function7;
                            j7 = j5;
                            function12 = function13;
                            modifier4 = modifier3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            function12 = function6;
                            function11 = function7;
                            function10 = function8;
                            shape3 = shape2;
                            j6 = j3;
                            j7 = j4;
                            dialogProperties3 = dialogProperties;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9111b(Composer composer2, int i21) {
                                    AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9111b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    function8 = function5;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            shape2 = shape;
                            if (composerMo14944y.mo14935p(shape2)) {
                            }
                            i5 |= i18;
                        } else {
                            shape2 = shape;
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    if ((100663296 & i3) != 0) {
                        if ((i4 & 256) == 0) {
                            i15 = 33554432;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    i12 = i4 & 512;
                    if (i12 != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i13 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i13;
                    }
                    if ((306783379 & i5) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function14 = function6;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i110) {
                                if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i110, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function15 = function6;
                                final Function2 function16 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i21, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function17 = function15;
                                        if (function17 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function17.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function16.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i110 = (i14 & 14) | 48 | (i14 & 896);
                        int i21 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e2, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i110 | (i21 & 7168) | (57344 & i21) | (458752 & i21) | (3670016 & i21) | (29360128 & i21) | (i21 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function14;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function15 = function6;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i111) {
                                if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i111, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function16 = function6;
                                final Function2 function17 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i22) {
                                        if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i22, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function18 = function16;
                                        if (function18 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function18.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function17.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i111 = (i14 & 14) | 48 | (i14 & 896);
                        int i22 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e3, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i111 | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function15;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9111b(Composer composer2, int i23) {
                                AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9111b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function7 = function4;
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        function8 = function5;
                        if (composerMo14944y.mo14911N(function8)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            shape2 = shape;
                            if (composerMo14944y.mo14935p(shape2)) {
                            }
                            i5 |= i18;
                        } else {
                            shape2 = shape;
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    if ((100663296 & i3) != 0) {
                        if ((i4 & 256) == 0) {
                            i15 = 33554432;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    i12 = i4 & 512;
                    if (i12 != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i13 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i13;
                    }
                    if ((306783379 & i5) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function16 = function6;
                        ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i112) {
                                if ((i112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i112, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function17 = function6;
                                final Function2 function18 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i23) {
                                        if ((i23 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i23, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function19 = function17;
                                        if (function19 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function19.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function18.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i112 = (i14 & 14) | 48 | (i14 & 896);
                        int i23 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e4, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i112 | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function16;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function17 = function6;
                        ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i113) {
                                if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i113, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function18 = function6;
                                final Function2 function19 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i24) {
                                        if ((i24 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i24, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function110 = function18;
                                        if (function110 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function110.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function19.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i113 = (i14 & 14) | 48 | (i14 & 896);
                        int i24 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e5, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i113 | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (3670016 & i24) | (29360128 & i24) | (i24 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function17;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9111b(Composer composer2, int i25) {
                                AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9111b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                function8 = function5;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function18 = function6;
                    ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i114) {
                            if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i114, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function19 = function6;
                            final Function2 function110 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i25) {
                                    if ((i25 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i25, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function111 = function19;
                                    if (function111 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function111.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function110.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i114 = (i14 & 14) | 48 | (i14 & 896);
                    int i25 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e6, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i114 | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function18;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function19 = function6;
                    ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i115) {
                            if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i115, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function110 = function6;
                            final Function2 function111 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i26) {
                                    if ((i26 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i26, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function112 = function110;
                                    if (function112 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function112.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function111.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i115 = (i14 & 14) | 48 | (i14 & 896);
                    int i26 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e7, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i115 | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function19;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i27) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function6 = function3;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    function7 = function4;
                    if (composerMo14944y.mo14911N(function7)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        function8 = function5;
                        if (composerMo14944y.mo14911N(function8)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            shape2 = shape;
                            if (composerMo14944y.mo14935p(shape2)) {
                            }
                            i5 |= i18;
                        } else {
                            shape2 = shape;
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    if ((100663296 & i3) != 0) {
                        if ((i4 & 256) == 0) {
                            i15 = 33554432;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    i12 = i4 & 512;
                    if (i12 != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i13 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i13;
                    }
                    if ((306783379 & i5) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function110 = function6;
                        ComposableLambda composableLambdaM16516e8 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i116) {
                                if ((i116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i116, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function111 = function6;
                                final Function2 function112 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i27) {
                                        if ((i27 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i27, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function113 = function111;
                                        if (function113 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function113.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function112.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i116 = (i14 & 14) | 48 | (i14 & 896);
                        int i27 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e8, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i116 | (i27 & 7168) | (57344 & i27) | (458752 & i27) | (3670016 & i27) | (29360128 & i27) | (i27 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function110;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function111 = function6;
                        ComposableLambda composableLambdaM16516e9 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i117) {
                                if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i117, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function112 = function6;
                                final Function2 function113 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i28) {
                                        if ((i28 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i28, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function114 = function112;
                                        if (function114 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function114.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function113.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i117 = (i14 & 14) | 48 | (i14 & 896);
                        int i28 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e9, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i117 | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (i28 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function111;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9111b(Composer composer2, int i29) {
                                AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9111b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                function8 = function5;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function112 = function6;
                    ComposableLambda composableLambdaM16516e10 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i118) {
                            if ((i118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i118, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function113 = function6;
                            final Function2 function114 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i29) {
                                    if ((i29 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i29, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function115 = function113;
                                    if (function115 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function115.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function114.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i118 = (i14 & 14) | 48 | (i14 & 896);
                    int i29 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e10, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i118 | (i29 & 7168) | (57344 & i29) | (458752 & i29) | (3670016 & i29) | (29360128 & i29) | (i29 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function112;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function113 = function6;
                    ComposableLambda composableLambdaM16516e11 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i119) {
                            if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i119, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function114 = function6;
                            final Function2 function115 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i210) {
                                    if ((i210 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i210, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function116 = function114;
                                    if (function116 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function116.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function115.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i119 = (i14 & 14) | 48 | (i14 & 896);
                    int i210 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e11, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i119 | (i210 & 7168) | (57344 & i210) | (458752 & i210) | (3670016 & i210) | (29360128 & i210) | (i210 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function113;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i211) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function7 = function4;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    function8 = function5;
                    if (composerMo14944y.mo14911N(function8)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function114 = function6;
                    ComposableLambda composableLambdaM16516e12 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1110) {
                            if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1110, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function115 = function6;
                            final Function2 function116 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i211) {
                                    if ((i211 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i211, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function117 = function115;
                                    if (function117 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function117.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function116.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1110 = (i14 & 14) | 48 | (i14 & 896);
                    int i211 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e12, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1110 | (i211 & 7168) | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211) | (i211 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function114;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function115 = function6;
                    ComposableLambda composableLambdaM16516e13 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1111) {
                            if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1111, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function116 = function6;
                            final Function2 function117 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i212) {
                                    if ((i212 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i212, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function118 = function116;
                                    if (function118 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function118.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function117.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1111 = (i14 & 14) | 48 | (i14 & 896);
                    int i212 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e13, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1111 | (i212 & 7168) | (57344 & i212) | (458752 & i212) | (3670016 & i212) | (29360128 & i212) | (i212 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function115;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i213) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function8 = function5;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                i5 |= i18;
            } else {
                shape2 = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i13 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i13;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function116 = function6;
                ComposableLambda composableLambdaM16516e14 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i1112) {
                        if ((i1112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i1112, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function117 = function6;
                        final Function2 function118 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i213) {
                                if ((i213 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i213, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function119 = function117;
                                if (function119 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function119.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function118.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i1112 = (i14 & 14) | 48 | (i14 & 896);
                int i213 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e14, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1112 | (i213 & 7168) | (57344 & i213) | (458752 & i213) | (3670016 & i213) | (29360128 & i213) | (i213 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function116;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function117 = function6;
                ComposableLambda composableLambdaM16516e15 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i1113) {
                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i1113, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function118 = function6;
                        final Function2 function119 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i214) {
                                if ((i214 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i214, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function1110 = function118;
                                if (function1110 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function1110.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function119.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i1113 = (i14 & 14) | 48 | (i14 & 896);
                int i214 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e15, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1113 | (i214 & 7168) | (57344 & i214) | (458752 & i214) | (3670016 & i214) | (29360128 & i214) | (i214 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function117;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9111b(Composer composer2, int i215) {
                        AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9111b((Composer) obj, ((Number) obj2).intValue());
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
                function6 = function3;
                if (composerMo14944y.mo14911N(function6)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    function7 = function4;
                    if (composerMo14944y.mo14911N(function7)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        function8 = function5;
                        if (composerMo14944y.mo14911N(function8)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            shape2 = shape;
                            if (composerMo14944y.mo14935p(shape2)) {
                            }
                            i5 |= i18;
                        } else {
                            shape2 = shape;
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    if ((100663296 & i3) != 0) {
                        if ((i4 & 256) == 0) {
                            i15 = 33554432;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    i12 = i4 & 512;
                    if (i12 != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i13 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i13;
                    }
                    if ((306783379 & i5) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function118 = function6;
                        ComposableLambda composableLambdaM16516e16 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i1114) {
                                if ((i1114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i1114, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function119 = function6;
                                final Function2 function1110 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i215) {
                                        if ((i215 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i215, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function1111 = function119;
                                        if (function1111 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function1111.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function1110.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i1114 = (i14 & 14) | 48 | (i14 & 896);
                        int i215 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e16, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1114 | (i215 & 7168) | (57344 & i215) | (458752 & i215) | (3670016 & i215) | (29360128 & i215) | (i215 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function118;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 64) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -3670017;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 128) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -29360129;
                            } else {
                                jM9420n = j3;
                            }
                            if ((i4 & 256) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                                i5 = (-234881025) & i5;
                            } else {
                                jM9434b = j4;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                            i14 = i5;
                            j5 = jM9434b;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                        }
                        Function2 function119 = function6;
                        ComposableLambda composableLambdaM16516e17 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9109b(Composer composer2, int i1115) {
                                if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1849673151, i1115, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                                }
                                float f3 = 8;
                                Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                                final Function2 function1110 = function6;
                                final Function2 function1111 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9110b(Composer composer3, int i216) {
                                        if ((i216 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1789213604, i216, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                        }
                                        Function2 function1112 = function1110;
                                        if (function1112 == null) {
                                            composer3.mo14936q(-647993954);
                                        } else {
                                            composer3.mo14936q(1918759619);
                                            function1112.invoke(composer3, 0);
                                        }
                                        composer3.mo14933n();
                                        function1111.invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9110b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 438);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9109b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        int i1115 = (i14 & 14) | 48 | (i14 & 896);
                        int i216 = i14 >> 3;
                        m9108b(function0, composableLambdaM16516e17, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1115 | (i216 & 7168) | (57344 & i216) | (458752 & i216) | (3670016 & i216) | (29360128 & i216) | (i216 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = medium;
                        j6 = jM9420n;
                        dialogProperties3 = dialogProperties2;
                        function10 = function9;
                        function11 = function7;
                        j7 = j5;
                        function12 = function119;
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9111b(Composer composer2, int i217) {
                                AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9111b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                function8 = function5;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1110 = function6;
                    ComposableLambda composableLambdaM16516e18 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1116) {
                            if ((i1116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1116, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1111 = function6;
                            final Function2 function1112 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i217) {
                                    if ((i217 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i217, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function1113 = function1111;
                                    if (function1113 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function1113.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1112.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1116 = (i14 & 14) | 48 | (i14 & 896);
                    int i217 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e18, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1116 | (i217 & 7168) | (57344 & i217) | (458752 & i217) | (3670016 & i217) | (29360128 & i217) | (i217 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1110;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1111 = function6;
                    ComposableLambda composableLambdaM16516e19 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1117) {
                            if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1117, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1112 = function6;
                            final Function2 function1113 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i218) {
                                    if ((i218 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i218, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function1114 = function1112;
                                    if (function1114 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function1114.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1113.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1117 = (i14 & 14) | 48 | (i14 & 896);
                    int i218 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e19, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1117 | (i218 & 7168) | (57344 & i218) | (458752 & i218) | (3670016 & i218) | (29360128 & i218) | (i218 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1111;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i219) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function7 = function4;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    function8 = function5;
                    if (composerMo14944y.mo14911N(function8)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1112 = function6;
                    ComposableLambda composableLambdaM16516e110 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1118) {
                            if ((i1118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1118, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1113 = function6;
                            final Function2 function1114 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i219) {
                                    if ((i219 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i219, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function1115 = function1113;
                                    if (function1115 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function1115.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1114.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1118 = (i14 & 14) | 48 | (i14 & 896);
                    int i219 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e110, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1118 | (i219 & 7168) | (57344 & i219) | (458752 & i219) | (3670016 & i219) | (29360128 & i219) | (i219 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1112;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1113 = function6;
                    ComposableLambda composableLambdaM16516e111 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i1119) {
                            if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i1119, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1114 = function6;
                            final Function2 function1115 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i2110) {
                                    if ((i2110 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i2110, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function1116 = function1114;
                                    if (function1116 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function1116.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1115.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i1119 = (i14 & 14) | 48 | (i14 & 896);
                    int i2110 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e111, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i1119 | (i2110 & 7168) | (57344 & i2110) | (458752 & i2110) | (3670016 & i2110) | (29360128 & i2110) | (i2110 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1113;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i2111) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function8 = function5;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                i5 |= i18;
            } else {
                shape2 = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i13 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i13;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function1114 = function6;
                ComposableLambda composableLambdaM16516e112 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11110) {
                        if ((i11110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11110, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function1115 = function6;
                        final Function2 function1116 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2111) {
                                if ((i2111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2111, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function1117 = function1115;
                                if (function1117 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function1117.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function1116.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11110 = (i14 & 14) | 48 | (i14 & 896);
                int i2111 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e112, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11110 | (i2111 & 7168) | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111) | (i2111 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function1114;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function1115 = function6;
                ComposableLambda composableLambdaM16516e113 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11111) {
                        if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11111, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function1116 = function6;
                        final Function2 function1117 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2112) {
                                if ((i2112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2112, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function1118 = function1116;
                                if (function1118 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function1118.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function1117.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11111 = (i14 & 14) | 48 | (i14 & 896);
                int i2112 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e113, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11111 | (i2112 & 7168) | (57344 & i2112) | (458752 & i2112) | (3670016 & i2112) | (29360128 & i2112) | (i2112 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function1115;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9111b(Composer composer2, int i2113) {
                        AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9111b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function6 = function3;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                function7 = function4;
                if (composerMo14944y.mo14911N(function7)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    function8 = function5;
                    if (composerMo14944y.mo14911N(function8)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i18;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1116 = function6;
                    ComposableLambda composableLambdaM16516e114 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i11112) {
                            if ((i11112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i11112, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1117 = function6;
                            final Function2 function1118 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i2113) {
                                    if ((i2113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i2113, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function1119 = function1117;
                                    if (function1119 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function1119.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1118.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i11112 = (i14 & 14) | 48 | (i14 & 896);
                    int i2113 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e114, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11112 | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113) | (3670016 & i2113) | (29360128 & i2113) | (i2113 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1116;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 64) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -3670017;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 128) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -29360129;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i4 & 256) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                            i5 = (-234881025) & i5;
                        } else {
                            jM9434b = j4;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                        i14 = i5;
                        j5 = jM9434b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                    }
                    Function2 function1117 = function6;
                    ComposableLambda composableLambdaM16516e115 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9109b(Composer composer2, int i11113) {
                            if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1849673151, i11113, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                            }
                            float f3 = 8;
                            Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                            final Function2 function1118 = function6;
                            final Function2 function1119 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9110b(Composer composer3, int i2114) {
                                    if ((i2114 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1789213604, i2114, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                    }
                                    Function2 function11110 = function1118;
                                    if (function11110 == null) {
                                        composer3.mo14936q(-647993954);
                                    } else {
                                        composer3.mo14936q(1918759619);
                                        function11110.invoke(composer3, 0);
                                    }
                                    composer3.mo14933n();
                                    function1119.invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9110b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 438);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9109b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i11113 = (i14 & 14) | 48 | (i14 & 896);
                    int i2114 = i14 >> 3;
                    m9108b(function0, composableLambdaM16516e115, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11113 | (i2114 & 7168) | (57344 & i2114) | (458752 & i2114) | (3670016 & i2114) | (29360128 & i2114) | (i2114 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = medium;
                    j6 = jM9420n;
                    dialogProperties3 = dialogProperties2;
                    function10 = function9;
                    function11 = function7;
                    j7 = j5;
                    function12 = function1117;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9111b(Composer composer2, int i2115) {
                            AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9111b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function8 = function5;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                i5 |= i18;
            } else {
                shape2 = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i13 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i13;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function1118 = function6;
                ComposableLambda composableLambdaM16516e116 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11114) {
                        if ((i11114 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11114, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function1119 = function6;
                        final Function2 function11110 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2115) {
                                if ((i2115 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2115, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function11111 = function1119;
                                if (function11111 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function11111.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function11110.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11114 = (i14 & 14) | 48 | (i14 & 896);
                int i2115 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e116, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11114 | (i2115 & 7168) | (57344 & i2115) | (458752 & i2115) | (3670016 & i2115) | (29360128 & i2115) | (i2115 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function1118;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function1119 = function6;
                ComposableLambda composableLambdaM16516e117 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11115) {
                        if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11115, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function11110 = function6;
                        final Function2 function11111 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2116) {
                                if ((i2116 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2116, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function11112 = function11110;
                                if (function11112 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function11112.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function11111.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11115 = (i14 & 14) | 48 | (i14 & 896);
                int i2116 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e117, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11115 | (i2116 & 7168) | (57344 & i2116) | (458752 & i2116) | (3670016 & i2116) | (29360128 & i2116) | (i2116 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function1119;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9111b(Composer composer2, int i2117) {
                        AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9111b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function7 = function4;
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                function8 = function5;
                if (composerMo14944y.mo14911N(function8)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i18;
                } else {
                    shape2 = shape;
                }
                i5 |= i18;
            } else {
                shape2 = shape;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i13 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i13;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function11110 = function6;
                ComposableLambda composableLambdaM16516e118 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11116) {
                        if ((i11116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11116, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function11111 = function6;
                        final Function2 function11112 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2117) {
                                if ((i2117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2117, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function11113 = function11111;
                                if (function11113 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function11113.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function11112.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11116 = (i14 & 14) | 48 | (i14 & 896);
                int i2117 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e118, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11116 | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117) | (3670016 & i2117) | (29360128 & i2117) | (i2117 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function11110;
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 64) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -3670017;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 128) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -29360129;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 256) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                        i5 = (-234881025) & i5;
                    } else {
                        jM9434b = j4;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                    i14 = i5;
                    j5 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
                }
                Function2 function11111 = function6;
                ComposableLambda composableLambdaM16516e119 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9109b(Composer composer2, int i11117) {
                        if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1849673151, i11117, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                        }
                        float f3 = 8;
                        Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                        final Function2 function11112 = function6;
                        final Function2 function11113 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9110b(Composer composer3, int i2118) {
                                if ((i2118 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1789213604, i2118, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                                }
                                Function2 function11114 = function11112;
                                if (function11114 == null) {
                                    composer3.mo14936q(-647993954);
                                } else {
                                    composer3.mo14936q(1918759619);
                                    function11114.invoke(composer3, 0);
                                }
                                composer3.mo14933n();
                                function11113.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9110b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 438);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9109b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i11117 = (i14 & 14) | 48 | (i14 & 896);
                int i2118 = i14 >> 3;
                m9108b(function0, composableLambdaM16516e119, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11117 | (i2118 & 7168) | (57344 & i2118) | (458752 & i2118) | (3670016 & i2118) | (29360128 & i2118) | (i2118 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = medium;
                j6 = jM9420n;
                dialogProperties3 = dialogProperties2;
                function10 = function9;
                function11 = function7;
                j7 = j5;
                function12 = function11111;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9111b(Composer composer2, int i2119) {
                        AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9111b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        function8 = function5;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i18;
            } else {
                shape2 = shape;
            }
            i5 |= i18;
        } else {
            shape2 = shape;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i5 |= i16;
        }
        if ((100663296 & i3) != 0) {
            if ((i4 & 256) == 0) {
                i15 = 33554432;
            } else {
                i15 = 33554432;
            }
            i5 |= i15;
        }
        i12 = i4 & 512;
        if (i12 != 0) {
            i5 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(dialogProperties)) {
                i13 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i13 = DriveFile.MODE_READ_ONLY;
            }
            i5 |= i13;
        }
        if ((306783379 & i5) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 64) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -3670017;
                } else {
                    medium = shape2;
                }
                if ((i4 & 128) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -29360129;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 256) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                    i5 = (-234881025) & i5;
                } else {
                    jM9434b = j4;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
                i14 = i5;
                j5 = jM9434b;
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 64) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -3670017;
                } else {
                    medium = shape2;
                }
                if ((i4 & 128) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -29360129;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 256) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                    i5 = (-234881025) & i5;
                } else {
                    jM9434b = j4;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
                i14 = i5;
                j5 = jM9434b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
            }
            Function2 function11112 = function6;
            ComposableLambda composableLambdaM16516e1110 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9109b(Composer composer2, int i11118) {
                    if ((i11118 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1849673151, i11118, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                    }
                    float f3 = 8;
                    Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                    final Function2 function11113 = function6;
                    final Function2 function11114 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9110b(Composer composer3, int i2119) {
                            if ((i2119 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1789213604, i2119, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                            }
                            Function2 function11115 = function11113;
                            if (function11115 == null) {
                                composer3.mo14936q(-647993954);
                            } else {
                                composer3.mo14936q(1918759619);
                                function11115.invoke(composer3, 0);
                            }
                            composer3.mo14933n();
                            function11114.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9110b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 438);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9109b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i11118 = (i14 & 14) | 48 | (i14 & 896);
            int i2119 = i14 >> 3;
            m9108b(function0, composableLambdaM16516e1110, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11118 | (i2119 & 7168) | (57344 & i2119) | (458752 & i2119) | (3670016 & i2119) | (29360128 & i2119) | (i2119 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape3 = medium;
            j6 = jM9420n;
            dialogProperties3 = dialogProperties2;
            function10 = function9;
            function11 = function7;
            j7 = j5;
            function12 = function11112;
            modifier4 = modifier3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 64) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -3670017;
                } else {
                    medium = shape2;
                }
                if ((i4 & 128) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -29360129;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 256) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                    i5 = (-234881025) & i5;
                } else {
                    jM9434b = j4;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
                i14 = i5;
                j5 = jM9434b;
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 64) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -3670017;
                } else {
                    medium = shape2;
                }
                if ((i4 & 128) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -29360129;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 256) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 21) & 14);
                    i5 = (-234881025) & i5;
                } else {
                    jM9434b = j4;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
                i14 = i5;
                j5 = jM9434b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-606536823, i14, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:74)");
            }
            Function2 function11113 = function6;
            ComposableLambda composableLambdaM16516e1111 = ComposableLambdaKt.m16516e(-1849673151, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9109b(Composer composer2, int i11119) {
                    if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1849673151, i11119, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:79)");
                    }
                    float f3 = 8;
                    Modifier modifierM5392j = PaddingKt.m5392j(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(2));
                    final Function2 function11114 = function6;
                    final Function2 function11115 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5392j);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    AlertDialogKt.m9030c(C1840Dp.m23553h(f3), C1840Dp.m23553h(12), ComposableLambdaKt.m16516e(1789213604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9110b(Composer composer3, int i21110) {
                            if ((i21110 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1789213604, i21110, -1, "androidx.compose.material.AlertDialog.<anonymous>.<anonymous>.<anonymous> (AndroidAlertDialog.android.kt:84)");
                            }
                            Function2 function11116 = function11114;
                            if (function11116 == null) {
                                composer3.mo14936q(-647993954);
                            } else {
                                composer3.mo14936q(1918759619);
                                function11116.invoke(composer3, 0);
                            }
                            composer3.mo14933n();
                            function11115.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9110b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 438);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9109b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i11119 = (i14 & 14) | 48 | (i14 & 896);
            int i21110 = i14 >> 3;
            m9108b(function0, composableLambdaM16516e1111, modifier3, function7, function9, medium, jM9420n, j5, dialogProperties2, composerMo14944y, i11119 | (i21110 & 7168) | (57344 & i21110) | (458752 & i21110) | (3670016 & i21110) | (29360128 & i21110) | (i21110 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape3 = medium;
            j6 = jM9420n;
            dialogProperties3 = dialogProperties2;
            function10 = function9;
            function11 = function7;
            j7 = j5;
            function12 = function11113;
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9111b(Composer composer2, int i21111) {
                    AndroidAlertDialog_androidKt.m9107a(function0, function2, modifier4, function12, function11, function10, shape3, j6, j7, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9111b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0113  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:120:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0160  */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:125:0x0167  */
    /* JADX WARN: Code duplicated, block: B:128:0x016b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0172  */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0185  */
    /* JADX WARN: Code duplicated, block: B:138:0x0195  */
    /* JADX WARN: Code duplicated, block: B:139:0x019f  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:148:0x020f  */
    /* JADX WARN: Code duplicated, block: B:152:0x021d  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    /* JADX INFO: renamed from: b */
    public static final void m9108b(final Function0 function0, final Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Shape shape, long j3, long j4, DialogProperties dialogProperties, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        Function2 function5;
        int i9;
        int i10;
        int i11;
        long jM9420n;
        long j5;
        int i12;
        int i13;
        Modifier modifier3;
        final Function2 function6;
        final Shape medium;
        final long jM9434b;
        DialogProperties dialogProperties2;
        final Modifier modifier4;
        final DialogProperties dialogProperties3;
        final Function2 function7;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i14;
        Composer composerMo14944y = composer.mo14944y(1035523925);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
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
                            if (composerMo14944y.mo14911N(function4)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((196608 & i3) != 0) {
                            i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                jM9420n = j3;
                                int i15 = composerMo14944y.mo14941v(jM9420n) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                                i5 |= i15;
                            } else {
                                jM9420n = j3;
                            }
                            i5 |= i15;
                        } else {
                            jM9420n = j3;
                        }
                        if ((i3 & 12582912) == 0) {
                            j5 = j4;
                            if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j5)) {
                                i14 = 4194304;
                            } else {
                                i14 = 8388608;
                            }
                            i5 |= i14;
                        } else {
                            j5 = j4;
                        }
                        i12 = i4 & 256;
                        if (i12 != 0) {
                            i5 |= 100663296;
                        } else if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(dialogProperties)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                            i5 |= i13;
                        }
                        if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i6 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i8 != 0) {
                                    function5 = null;
                                }
                                function6 = i10 == 0 ? function4 : null;
                                if ((i4 & 32) != 0) {
                                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                    i5 &= -458753;
                                } else {
                                    medium = shape;
                                }
                                if ((i4 & 64) != 0) {
                                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                    i5 &= -29360129;
                                } else {
                                    jM9434b = j5;
                                }
                                if (i12 != 0) {
                                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties2 = dialogProperties;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                function6 = function4;
                                dialogProperties2 = dialogProperties;
                                modifier3 = modifier2;
                                jM9434b = j5;
                                medium = shape;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                            }
                            final Modifier modifier5 = modifier3;
                            final Function2 function8 = function5;
                            final Function2 function9 = function6;
                            final Shape shape2 = medium;
                            final long j7 = jM9420n;
                            final long j8 = jM9434b;
                            Function2<Composer, Integer, Unit> function10 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9112b(Composer composer2, int i16) {
                                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                    }
                                    AlertDialogKt.m9029b(function2, modifier5, function8, function9, shape2, j7, j8, composer2, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9112b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            };
                            Modifier modifier6 = modifier3;
                            AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function10, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier6;
                            dialogProperties3 = dialogProperties2;
                            function7 = function5;
                            j6 = jM9420n;
                        } else {
                            composerMo14944y.mo14930k();
                            function6 = function4;
                            modifier4 = modifier2;
                            function7 = function5;
                            jM9434b = j5;
                            j6 = jM9420n;
                            medium = shape;
                            dialogProperties3 = dialogProperties;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9113b(Composer composer2, int i16) {
                                    AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9113b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9420n = j3;
                            if (composerMo14944y.mo14941v(jM9420n)) {
                            }
                            i5 |= i15;
                        } else {
                            jM9420n = j3;
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i14 = 4194304;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    } else {
                        j5 = j4;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier7 = modifier3;
                        final Function2 function11 = function5;
                        final Function2 function12 = function6;
                        final Shape shape3 = medium;
                        final long j9 = jM9420n;
                        final long j10 = jM9434b;
                        Function2<Composer, Integer, Unit> function13 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier7, function11, function12, shape3, j9, j10, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier8 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function13, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier8;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier9 = modifier3;
                        final Function2 function14 = function5;
                        final Function2 function15 = function6;
                        final Shape shape4 = medium;
                        final long j11 = jM9420n;
                        final long j12 = jM9434b;
                        Function2<Composer, Integer, Unit> function16 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier9, function14, function15, shape4, j11, j12, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier10 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function16, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier10;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9113b(Composer composer2, int i16) {
                                AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9113b((Composer) obj, ((Number) obj2).intValue());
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
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9420n = j3;
                            if (composerMo14944y.mo14941v(jM9420n)) {
                            }
                            i5 |= i15;
                        } else {
                            jM9420n = j3;
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i14 = 4194304;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    } else {
                        j5 = j4;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier11 = modifier3;
                        final Function2 function17 = function5;
                        final Function2 function18 = function6;
                        final Shape shape5 = medium;
                        final long j13 = jM9420n;
                        final long j14 = jM9434b;
                        Function2<Composer, Integer, Unit> function19 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier11, function17, function18, shape5, j13, j14, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier12 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function19, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier12;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier13 = modifier3;
                        final Function2 function110 = function5;
                        final Function2 function111 = function6;
                        final Shape shape6 = medium;
                        final long j15 = jM9420n;
                        final long j16 = jM9434b;
                        Function2<Composer, Integer, Unit> function112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier13, function110, function111, shape6, j15, j16, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier14 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function112, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier14;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9113b(Composer composer2, int i16) {
                                AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9113b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier15 = modifier3;
                    final Function2 function113 = function5;
                    final Function2 function114 = function6;
                    final Shape shape7 = medium;
                    final long j17 = jM9420n;
                    final long j18 = jM9434b;
                    Function2<Composer, Integer, Unit> function115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier15, function113, function114, shape7, j17, j18, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier16 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function115, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier16;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier17 = modifier3;
                    final Function2 function116 = function5;
                    final Function2 function117 = function6;
                    final Shape shape8 = medium;
                    final long j19 = jM9420n;
                    final long j110 = jM9434b;
                    Function2<Composer, Integer, Unit> function118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier17, function116, function117, shape8, j19, j110, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier18 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function118, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier18;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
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
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9420n = j3;
                            if (composerMo14944y.mo14941v(jM9420n)) {
                            }
                            i5 |= i15;
                        } else {
                            jM9420n = j3;
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i14 = 4194304;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    } else {
                        j5 = j4;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier19 = modifier3;
                        final Function2 function119 = function5;
                        final Function2 function1110 = function6;
                        final Shape shape9 = medium;
                        final long j111 = jM9420n;
                        final long j112 = jM9434b;
                        Function2<Composer, Integer, Unit> function1111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier19, function119, function1110, shape9, j111, j112, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier110 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier110;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier111 = modifier3;
                        final Function2 function1112 = function5;
                        final Function2 function1113 = function6;
                        final Shape shape10 = medium;
                        final long j113 = jM9420n;
                        final long j114 = jM9434b;
                        Function2<Composer, Integer, Unit> function1114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier111, function1112, function1113, shape10, j113, j114, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier112 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1114, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier112;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9113b(Composer composer2, int i16) {
                                AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9113b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier113 = modifier3;
                    final Function2 function1115 = function5;
                    final Function2 function1116 = function6;
                    final Shape shape11 = medium;
                    final long j115 = jM9420n;
                    final long j116 = jM9434b;
                    Function2<Composer, Integer, Unit> function1117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier113, function1115, function1116, shape11, j115, j116, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier114 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1117, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier114;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier115 = modifier3;
                    final Function2 function1118 = function5;
                    final Function2 function1119 = function6;
                    final Shape shape12 = medium;
                    final long j117 = jM9420n;
                    final long j118 = jM9434b;
                    Function2<Composer, Integer, Unit> function11110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier115, function1118, function1119, shape12, j117, j118, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier116 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11110, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier116;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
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
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier117 = modifier3;
                    final Function2 function11111 = function5;
                    final Function2 function11112 = function6;
                    final Shape shape13 = medium;
                    final long j119 = jM9420n;
                    final long j1110 = jM9434b;
                    Function2<Composer, Integer, Unit> function11113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier117, function11111, function11112, shape13, j119, j1110, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier118 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11113, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier118;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier119 = modifier3;
                    final Function2 function11114 = function5;
                    final Function2 function11115 = function6;
                    final Shape shape14 = medium;
                    final long j1111 = jM9420n;
                    final long j1112 = jM9434b;
                    Function2<Composer, Integer, Unit> function11116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier119, function11114, function11115, shape14, j1111, j1112, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier1110 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11116, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1110;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9420n = j3;
                    if (composerMo14944y.mo14941v(jM9420n)) {
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                i5 |= i15;
            } else {
                jM9420n = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            } else {
                j5 = j4;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier1111 = modifier3;
                final Function2 function11117 = function5;
                final Function2 function11118 = function6;
                final Shape shape15 = medium;
                final long j1113 = jM9420n;
                final long j1114 = jM9434b;
                Function2<Composer, Integer, Unit> function11119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier1111, function11117, function11118, shape15, j1113, j1114, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier1112 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11119, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1112;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier1113 = modifier3;
                final Function2 function111110 = function5;
                final Function2 function111111 = function6;
                final Shape shape16 = medium;
                final long j1115 = jM9420n;
                final long j1116 = jM9434b;
                Function2<Composer, Integer, Unit> function111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier1113, function111110, function111111, shape16, j1115, j1116, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier1114 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111112, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1114;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9113b(Composer composer2, int i16) {
                        AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9113b((Composer) obj, ((Number) obj2).intValue());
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
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((196608 & i3) != 0) {
                        i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            jM9420n = j3;
                            if (composerMo14944y.mo14941v(jM9420n)) {
                            }
                            i5 |= i15;
                        } else {
                            jM9420n = j3;
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i3 & 12582912) == 0) {
                        j5 = j4;
                        if ((i4 & 128) == 0) {
                            i14 = 4194304;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    } else {
                        j5 = j4;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(dialogProperties)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier1115 = modifier3;
                        final Function2 function111113 = function5;
                        final Function2 function111114 = function6;
                        final Shape shape17 = medium;
                        final long j1117 = jM9420n;
                        final long j1118 = jM9434b;
                        Function2<Composer, Integer, Unit> function111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier1115, function111113, function111114, shape17, j1117, j1118, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier1116 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111115, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier1116;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                function5 = null;
                            }
                            if (i10 == 0) {
                            }
                            if ((i4 & 32) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -458753;
                            } else {
                                medium = shape;
                            }
                            if ((i4 & 64) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM9434b = j5;
                            }
                            if (i12 != 0) {
                                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties2 = dialogProperties;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                        }
                        final Modifier modifier1117 = modifier3;
                        final Function2 function111116 = function5;
                        final Function2 function111117 = function6;
                        final Shape shape18 = medium;
                        final long j1119 = jM9420n;
                        final long j11110 = jM9434b;
                        Function2<Composer, Integer, Unit> function111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9112b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                                }
                                AlertDialogKt.m9029b(function2, modifier1117, function111116, function111117, shape18, j1119, j11110, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9112b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Modifier modifier1118 = modifier3;
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111118, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier1118;
                        dialogProperties3 = dialogProperties2;
                        function7 = function5;
                        j6 = jM9420n;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9113b(Composer composer2, int i16) {
                                AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9113b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier1119 = modifier3;
                    final Function2 function111119 = function5;
                    final Function2 function1111110 = function6;
                    final Shape shape19 = medium;
                    final long j11111 = jM9420n;
                    final long j11112 = jM9434b;
                    Function2<Composer, Integer, Unit> function1111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier1119, function111119, function1111110, shape19, j11111, j11112, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier11110 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111111, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11110;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier11111 = modifier3;
                    final Function2 function1111112 = function5;
                    final Function2 function1111113 = function6;
                    final Shape shape110 = medium;
                    final long j11113 = jM9420n;
                    final long j11114 = jM9434b;
                    Function2<Composer, Integer, Unit> function1111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier11111, function1111112, function1111113, shape110, j11113, j11114, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier11112 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111114, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11112;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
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
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier11113 = modifier3;
                    final Function2 function1111115 = function5;
                    final Function2 function1111116 = function6;
                    final Shape shape111 = medium;
                    final long j11115 = jM9420n;
                    final long j11116 = jM9434b;
                    Function2<Composer, Integer, Unit> function1111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier11113, function1111115, function1111116, shape111, j11115, j11116, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier11114 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111117, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11114;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier11115 = modifier3;
                    final Function2 function1111118 = function5;
                    final Function2 function1111119 = function6;
                    final Shape shape112 = medium;
                    final long j11117 = jM9420n;
                    final long j11118 = jM9434b;
                    Function2<Composer, Integer, Unit> function11111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier11115, function1111118, function1111119, shape112, j11117, j11118, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier11116 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11111110, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11116;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9420n = j3;
                    if (composerMo14944y.mo14941v(jM9420n)) {
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                i5 |= i15;
            } else {
                jM9420n = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            } else {
                j5 = j4;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier11117 = modifier3;
                final Function2 function11111111 = function5;
                final Function2 function11111112 = function6;
                final Shape shape113 = medium;
                final long j11119 = jM9420n;
                final long j111110 = jM9434b;
                Function2<Composer, Integer, Unit> function11111113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier11117, function11111111, function11111112, shape113, j11119, j111110, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier11118 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11111113, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier11118;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier11119 = modifier3;
                final Function2 function11111114 = function5;
                final Function2 function11111115 = function6;
                final Shape shape114 = medium;
                final long j111111 = jM9420n;
                final long j111112 = jM9434b;
                Function2<Composer, Integer, Unit> function11111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier11119, function11111114, function11111115, shape114, j111111, j111112, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier111110 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11111116, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111110;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9113b(Composer composer2, int i16) {
                        AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9113b((Composer) obj, ((Number) obj2).intValue());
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
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((196608 & i3) != 0) {
                    i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        jM9420n = j3;
                        if (composerMo14944y.mo14941v(jM9420n)) {
                        }
                        i5 |= i15;
                    } else {
                        jM9420n = j3;
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                if ((i3 & 12582912) == 0) {
                    j5 = j4;
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                } else {
                    j5 = j4;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(dialogProperties)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier111111 = modifier3;
                    final Function2 function11111117 = function5;
                    final Function2 function11111118 = function6;
                    final Shape shape115 = medium;
                    final long j111113 = jM9420n;
                    final long j111114 = jM9434b;
                    Function2<Composer, Integer, Unit> function11111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier111111, function11111117, function11111118, shape115, j111113, j111114, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier111112 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11111119, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111112;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if (i10 == 0) {
                        }
                        if ((i4 & 32) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -458753;
                        } else {
                            medium = shape;
                        }
                        if ((i4 & 64) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM9434b = j5;
                        }
                        if (i12 != 0) {
                            dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties2 = dialogProperties;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                    }
                    final Modifier modifier111113 = modifier3;
                    final Function2 function111111110 = function5;
                    final Function2 function111111111 = function6;
                    final Shape shape116 = medium;
                    final long j111115 = jM9420n;
                    final long j111116 = jM9434b;
                    Function2<Composer, Integer, Unit> function111111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9112b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                            }
                            AlertDialogKt.m9029b(function2, modifier111113, function111111110, function111111111, shape116, j111115, j111116, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9112b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Modifier modifier111114 = modifier3;
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111111112, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111114;
                    dialogProperties3 = dialogProperties2;
                    function7 = function5;
                    j6 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9113b(Composer composer2, int i16) {
                            AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9113b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9420n = j3;
                    if (composerMo14944y.mo14941v(jM9420n)) {
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                i5 |= i15;
            } else {
                jM9420n = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            } else {
                j5 = j4;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier111115 = modifier3;
                final Function2 function111111113 = function5;
                final Function2 function111111114 = function6;
                final Shape shape117 = medium;
                final long j111117 = jM9420n;
                final long j111118 = jM9434b;
                Function2<Composer, Integer, Unit> function111111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier111115, function111111113, function111111114, shape117, j111117, j111118, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier111116 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111111115, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111116;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier111117 = modifier3;
                final Function2 function111111116 = function5;
                final Function2 function111111117 = function6;
                final Shape shape118 = medium;
                final long j111119 = jM9420n;
                final long j1111110 = jM9434b;
                Function2<Composer, Integer, Unit> function111111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier111117, function111111116, function111111117, shape118, j111119, j1111110, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier111118 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function111111118, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111118;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9113b(Composer composer2, int i16) {
                        AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9113b((Composer) obj, ((Number) obj2).intValue());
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
                if (composerMo14944y.mo14911N(function4)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((196608 & i3) != 0) {
                i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    jM9420n = j3;
                    if (composerMo14944y.mo14941v(jM9420n)) {
                    }
                    i5 |= i15;
                } else {
                    jM9420n = j3;
                }
                i5 |= i15;
            } else {
                jM9420n = j3;
            }
            if ((i3 & 12582912) == 0) {
                j5 = j4;
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            } else {
                j5 = j4;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(dialogProperties)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier111119 = modifier3;
                final Function2 function111111119 = function5;
                final Function2 function1111111110 = function6;
                final Shape shape119 = medium;
                final long j1111111 = jM9420n;
                final long j1111112 = jM9434b;
                Function2<Composer, Integer, Unit> function1111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier111119, function111111119, function1111111110, shape119, j1111111, j1111112, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier1111110 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111111111, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111110;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if (i10 == 0) {
                    }
                    if ((i4 & 32) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -458753;
                    } else {
                        medium = shape;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM9434b = j5;
                    }
                    if (i12 != 0) {
                        dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties2 = dialogProperties;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
                }
                final Modifier modifier1111111 = modifier3;
                final Function2 function1111111112 = function5;
                final Function2 function1111111113 = function6;
                final Shape shape1110 = medium;
                final long j1111113 = jM9420n;
                final long j1111114 = jM9434b;
                Function2<Composer, Integer, Unit> function1111111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9112b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                        }
                        AlertDialogKt.m9029b(function2, modifier1111111, function1111111112, function1111111113, shape1110, j1111113, j1111114, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9112b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Modifier modifier1111112 = modifier3;
                AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111111114, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111112;
                dialogProperties3 = dialogProperties2;
                function7 = function5;
                j6 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9113b(Composer composer2, int i16) {
                        AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9113b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        if ((196608 & i3) != 0) {
            i5 |= ((i4 & 32) == 0 || !composerMo14944y.mo14935p(shape)) ? 65536 : 131072;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                jM9420n = j3;
                if (composerMo14944y.mo14941v(jM9420n)) {
                }
                i5 |= i15;
            } else {
                jM9420n = j3;
            }
            i5 |= i15;
        } else {
            jM9420n = j3;
        }
        if ((i3 & 12582912) == 0) {
            j5 = j4;
            if ((i4 & 128) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i5 |= i14;
        } else {
            j5 = j4;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(dialogProperties)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -458753;
                } else {
                    medium = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -458753;
                } else {
                    medium = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
            }
            final Modifier modifier1111113 = modifier3;
            final Function2 function1111111115 = function5;
            final Function2 function1111111116 = function6;
            final Shape shape1111 = medium;
            final long j1111115 = jM9420n;
            final long j1111116 = jM9434b;
            Function2<Composer, Integer, Unit> function1111111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9112b(Composer composer2, int i16) {
                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                    }
                    AlertDialogKt.m9029b(function2, modifier1111113, function1111111115, function1111111116, shape1111, j1111115, j1111116, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9112b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            };
            Modifier modifier1111114 = modifier3;
            AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function1111111117, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier1111114;
            dialogProperties3 = dialogProperties2;
            function7 = function5;
            j6 = jM9420n;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -458753;
                } else {
                    medium = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if (i10 == 0) {
                }
                if ((i4 & 32) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -458753;
                } else {
                    medium = shape;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM9434b = j5;
                }
                if (i12 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties2 = dialogProperties;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1035523925, i5, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:135)");
            }
            final Modifier modifier1111115 = modifier3;
            final Function2 function1111111118 = function5;
            final Function2 function1111111119 = function6;
            final Shape shape1112 = medium;
            final long j1111117 = jM9420n;
            final long j1111118 = jM9434b;
            Function2<Composer, Integer, Unit> function11111111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9112b(Composer composer2, int i16) {
                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1787418772, i16, -1, "androidx.compose.material.AlertDialog.<anonymous> (AndroidAlertDialog.android.kt:140)");
                    }
                    AlertDialogKt.m9029b(function2, modifier1111115, function1111111118, function1111111119, shape1112, j1111117, j1111118, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9112b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            };
            Modifier modifier1111116 = modifier3;
            AndroidDialog_androidKt.m23810a(function0, dialogProperties2, ComposableLambdaKt.m16516e(-1787418772, true, function11111111110, composerMo14944y, 54), composerMo14944y, ((i5 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 14) | 384, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier1111116;
            dialogProperties3 = dialogProperties2;
            function7 = function5;
            j6 = jM9420n;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9113b(Composer composer2, int i16) {
                    AndroidAlertDialog_androidKt.m9108b(function0, function2, modifier4, function7, function6, medium, j6, jM9434b, dialogProperties3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9113b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
