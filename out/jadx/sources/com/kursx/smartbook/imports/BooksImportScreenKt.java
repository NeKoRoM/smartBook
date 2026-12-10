package com.kursx.smartbook.imports;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextFieldColors;
import androidx.compose.material.TextFieldDefaults;
import androidx.compose.material.TextKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.res.PainterResources_androidKt;
import androidx.compose.p005ui.res.PrimitiveResources_androidKt;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008d\u0001\u0010\u000e\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001am\u0010'\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00012\u0006\u0010%\u001a\u00020$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b'\u0010(¨\u0006*²\u0006\u000e\u0010)\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", "", "Lkotlin/Function0;", "", "sites", "Lkotlin/Function1;", "onClickSearch", "onClickCreate", "onClickTxt", "onClickImport", "onClickPdf", "onClickClose", "Landroidx/compose/ui/Modifier;", "modifier", "g", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/painter/Painter;", "image", "text", "Landroidx/compose/ui/graphics/Color;", "textColor", "descriptionColor", "onClick", "description", "i", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "themeColor", "transparentThemeColor", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "searchPainter", "arrowPainter", "borderColor", "hintColor", "hintText", "searchText", "Landroidx/compose/ui/unit/Dp;", "fieldHeight", "onSearch", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/graphics/painter/Painter;JJJLjava/lang/String;Ljava/lang/String;FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "value", "imports_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BooksImportScreenKt {
    /* JADX WARN: Code duplicated, block: B:102:0x028f  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:98:0x0284  */
    /* JADX INFO: renamed from: g */
    public static final void m103654g(final Map sites, final Function1 onClickSearch, final Function0 onClickCreate, final Function0 onClickTxt, final Function0 onClickImport, final Function0 onClickPdf, final Function0 onClickClose, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(sites, "sites");
        Intrinsics.m151744j(onClickSearch, "onClickSearch");
        Intrinsics.m151744j(onClickCreate, "onClickCreate");
        Intrinsics.m151744j(onClickTxt, "onClickTxt");
        Intrinsics.m151744j(onClickImport, "onClickImport");
        Intrinsics.m151744j(onClickPdf, "onClickPdf");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        Composer composerMo14944y = composer.mo14944y(-1882964698);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(sites) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickSearch) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickCreate) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickTxt) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickImport) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickPdf) ? 131072 : 65536;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickClose) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i6 = i4 & 128;
        if (i6 == 0) {
            if ((12582912 & i3) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 8388608 : 4194304;
            }
            if ((i5 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1882964698, i5, -1, "com.kursx.smartbook.imports.BooksImportScreen (BooksImportScreen.kt:61)");
                }
                String strM21601a = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117713c, composerMo14944y, 0);
                String strM21601a2 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117672X5, composerMo14944y, 0);
                String strM21601a3 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117663W5, composerMo14944y, 0);
                String strM21601a4 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117812m6, composerMo14944y, 0);
                String strM21601a5 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117724d0, composerMo14944y, 0);
                List listO0 = StringsKt.m157995O0(StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117649V0, composerMo14944y, 0), new String[]{"\n\n"}, false, 0, 6, null);
                String str = (String) listO0.get(0);
                String str2 = listO0.get(1) + "\n" + listO0.get(2);
                String strM21601a6 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117833p0, composerMo14944y, 0);
                String strM21601a7 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117861s1, composerMo14944y, 0);
                String strM21601a8 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117653V4, composerMo14944y, 0);
                String strM21601a9 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117834p1, composerMo14944y, 0);
                long jM21586a = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114198j, composerMo14944y, 0);
                long jM21586a2 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114203o, composerMo14944y, 0);
                long jM21586a3 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114183H, composerMo14944y, 0);
                long jM21586a4 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114182G, composerMo14944y, 0);
                long jM21586a5 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114205q, composerMo14944y, 0);
                long jM21586a6 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114185J, composerMo14944y, 0);
                long jM21586a7 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114206r, composerMo14944y, 0);
                Painter painterM21596c = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114248h, composerMo14944y, 0);
                Painter painterM21596c2 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114265y, composerMo14944y, 0);
                Painter painterM21596c3 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114238S, composerMo14944y, 0);
                Painter painterM21596c4 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114254n, composerMo14944y, 0);
                Painter painterM21596c5 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114266z, composerMo14944y, 0);
                Painter painterM21596c6 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114226G, composerMo14944y, 0);
                Painter painterM21596c7 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114241a, composerMo14944y, 0);
                float fM21597a = PrimitiveResources_androidKt.m21597a(com.kursx.smartbook.res.R.dimen.f114216b, composerMo14944y, 0);
                Modifier modifierM5450C = SizeKt.m5450C(PaddingKt.m5391i(BackgroundKt.m3852b(modifier3, ColorKt.m17848b(1375731712), null, 2, null), C1840Dp.m23553h(32)), null, false, 3, null);
                RoundedCornerShape roundedCornerShapeM6878c = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(10));
                float fM23553h = C1840Dp.m23553h(8);
                BooksImportScreenKt$BooksImportScreen$1 booksImportScreenKt$BooksImportScreen$1 = new BooksImportScreenKt$BooksImportScreen$1(painterM21596c6, painterM21596c7, jM21586a7, jM21586a3, jM21586a5, strM21601a2, strM21601a3, fM21597a, onClickSearch, jM21586a4, str, str2, strM21601a4, sites, jM21586a6, painterM21596c2, strM21601a6, jM21586a, onClickCreate, painterM21596c3, strM21601a7, onClickTxt, strM21601a8, painterM21596c4, onClickImport, painterM21596c5, strM21601a9, onClickPdf, strM21601a, onClickClose, painterM21596c, strM21601a5);
                composer2 = composerMo14944y;
                SurfaceKt.m10177a(modifierM5450C, roundedCornerShapeM6878c, jM21586a2, 0L, null, fM23553h, ComposableLambdaKt.m16516e(1433022306, true, booksImportScreenKt$BooksImportScreen$1, composer2, 54), composer2, 1769472, 24);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103655h(sites, onClickSearch, onClickCreate, onClickTxt, onClickImport, onClickPdf, onClickClose, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 12582912;
        modifier2 = modifier;
        if ((i5 & 4793491) == 4793490) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1882964698, i5, -1, "com.kursx.smartbook.imports.BooksImportScreen (BooksImportScreen.kt:61)");
            }
            String strM21601a10 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117713c, composerMo14944y, 0);
            String strM21601a11 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117672X5, composerMo14944y, 0);
            String strM21601a12 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117663W5, composerMo14944y, 0);
            String strM21601a13 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117812m6, composerMo14944y, 0);
            String strM21601a14 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117724d0, composerMo14944y, 0);
            List listO1 = StringsKt.m157995O0(StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117649V0, composerMo14944y, 0), new String[]{"\n\n"}, false, 0, 6, null);
            String str3 = (String) listO1.get(0);
            String str4 = listO1.get(1) + "\n" + listO1.get(2);
            String strM21601a15 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117833p0, composerMo14944y, 0);
            String strM21601a16 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117861s1, composerMo14944y, 0);
            String strM21601a17 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117653V4, composerMo14944y, 0);
            String strM21601a18 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117834p1, composerMo14944y, 0);
            long jM21586a8 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114198j, composerMo14944y, 0);
            long jM21586a9 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114203o, composerMo14944y, 0);
            long jM21586a10 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114183H, composerMo14944y, 0);
            long jM21586a11 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114182G, composerMo14944y, 0);
            long jM21586a12 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114205q, composerMo14944y, 0);
            long jM21586a13 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114185J, composerMo14944y, 0);
            long jM21586a14 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114206r, composerMo14944y, 0);
            Painter painterM21596c8 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114248h, composerMo14944y, 0);
            Painter painterM21596c9 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114265y, composerMo14944y, 0);
            Painter painterM21596c10 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114238S, composerMo14944y, 0);
            Painter painterM21596c11 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114254n, composerMo14944y, 0);
            Painter painterM21596c12 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114266z, composerMo14944y, 0);
            Painter painterM21596c13 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114226G, composerMo14944y, 0);
            Painter painterM21596c14 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114241a, composerMo14944y, 0);
            float fM21597a2 = PrimitiveResources_androidKt.m21597a(com.kursx.smartbook.res.R.dimen.f114216b, composerMo14944y, 0);
            Modifier modifierM5450C2 = SizeKt.m5450C(PaddingKt.m5391i(BackgroundKt.m3852b(modifier3, ColorKt.m17848b(1375731712), null, 2, null), C1840Dp.m23553h(32)), null, false, 3, null);
            RoundedCornerShape roundedCornerShapeM6878c2 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(10));
            float fM23553h2 = C1840Dp.m23553h(8);
            BooksImportScreenKt$BooksImportScreen$1 booksImportScreenKt$BooksImportScreen$2 = new BooksImportScreenKt$BooksImportScreen$1(painterM21596c13, painterM21596c14, jM21586a14, jM21586a10, jM21586a12, strM21601a11, strM21601a12, fM21597a2, onClickSearch, jM21586a11, str3, str4, strM21601a13, sites, jM21586a13, painterM21596c9, strM21601a15, jM21586a8, onClickCreate, painterM21596c10, strM21601a16, onClickTxt, strM21601a17, painterM21596c11, onClickImport, painterM21596c12, strM21601a18, onClickPdf, strM21601a10, onClickClose, painterM21596c8, strM21601a14);
            composer2 = composerMo14944y;
            SurfaceKt.m10177a(modifierM5450C2, roundedCornerShapeM6878c2, jM21586a9, 0L, null, fM23553h2, ComposableLambdaKt.m16516e(1433022306, true, booksImportScreenKt$BooksImportScreen$2, composer2, 54), composer2, 1769472, 24);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1882964698, i5, -1, "com.kursx.smartbook.imports.BooksImportScreen (BooksImportScreen.kt:61)");
            }
            String strM21601a19 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117713c, composerMo14944y, 0);
            String strM21601a110 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117672X5, composerMo14944y, 0);
            String strM21601a111 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117663W5, composerMo14944y, 0);
            String strM21601a112 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117812m6, composerMo14944y, 0);
            String strM21601a113 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117724d0, composerMo14944y, 0);
            List listO2 = StringsKt.m157995O0(StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117649V0, composerMo14944y, 0), new String[]{"\n\n"}, false, 0, 6, null);
            String str5 = (String) listO2.get(0);
            String str6 = listO2.get(1) + "\n" + listO2.get(2);
            String strM21601a114 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117833p0, composerMo14944y, 0);
            String strM21601a115 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117861s1, composerMo14944y, 0);
            String strM21601a116 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117653V4, composerMo14944y, 0);
            String strM21601a117 = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117834p1, composerMo14944y, 0);
            long jM21586a15 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114198j, composerMo14944y, 0);
            long jM21586a16 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114203o, composerMo14944y, 0);
            long jM21586a17 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114183H, composerMo14944y, 0);
            long jM21586a18 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114182G, composerMo14944y, 0);
            long jM21586a19 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114205q, composerMo14944y, 0);
            long jM21586a110 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114185J, composerMo14944y, 0);
            long jM21586a111 = ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114206r, composerMo14944y, 0);
            Painter painterM21596c15 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114248h, composerMo14944y, 0);
            Painter painterM21596c16 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114265y, composerMo14944y, 0);
            Painter painterM21596c17 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114238S, composerMo14944y, 0);
            Painter painterM21596c18 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114254n, composerMo14944y, 0);
            Painter painterM21596c19 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114266z, composerMo14944y, 0);
            Painter painterM21596c110 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114226G, composerMo14944y, 0);
            Painter painterM21596c111 = PainterResources_androidKt.m21596c(com.kursx.smartbook.res.R.drawable.f114241a, composerMo14944y, 0);
            float fM21597a3 = PrimitiveResources_androidKt.m21597a(com.kursx.smartbook.res.R.dimen.f114216b, composerMo14944y, 0);
            Modifier modifierM5450C3 = SizeKt.m5450C(PaddingKt.m5391i(BackgroundKt.m3852b(modifier3, ColorKt.m17848b(1375731712), null, 2, null), C1840Dp.m23553h(32)), null, false, 3, null);
            RoundedCornerShape roundedCornerShapeM6878c3 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(10));
            float fM23553h3 = C1840Dp.m23553h(8);
            BooksImportScreenKt$BooksImportScreen$1 booksImportScreenKt$BooksImportScreen$3 = new BooksImportScreenKt$BooksImportScreen$1(painterM21596c110, painterM21596c111, jM21586a111, jM21586a17, jM21586a19, strM21601a110, strM21601a111, fM21597a3, onClickSearch, jM21586a18, str5, str6, strM21601a112, sites, jM21586a110, painterM21596c16, strM21601a114, jM21586a15, onClickCreate, painterM21596c17, strM21601a115, onClickTxt, strM21601a116, painterM21596c18, onClickImport, painterM21596c19, strM21601a117, onClickPdf, strM21601a19, onClickClose, painterM21596c15, strM21601a113);
            composer2 = composerMo14944y;
            SurfaceKt.m10177a(modifierM5450C3, roundedCornerShapeM6878c3, jM21586a16, 0L, null, fM23553h3, ComposableLambdaKt.m16516e(1433022306, true, booksImportScreenKt$BooksImportScreen$3, composer2, 54), composer2, 1769472, 24);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BooksImportScreenKt.m103655h(sites, onClickSearch, onClickCreate, onClickTxt, onClickImport, onClickPdf, onClickClose, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m103655h(Map map, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103654g(map, function1, function0, function2, function3, function4, function5, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0214  */
    /* JADX WARN: Code duplicated, block: B:107:0x0220  */
    /* JADX WARN: Code duplicated, block: B:108:0x0224  */
    /* JADX WARN: Code duplicated, block: B:111:0x0243  */
    /* JADX WARN: Code duplicated, block: B:113:0x0251  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x0360  */
    /* JADX WARN: Code duplicated, block: B:123:0x036a  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e  */
    /* JADX WARN: Code duplicated, block: B:95:0x016a  */
    /* JADX WARN: Code duplicated, block: B:96:0x016e  */
    /* JADX WARN: Code duplicated, block: B:99:0x018d  */
    /* JADX INFO: renamed from: i */
    public static final void m103656i(final Painter painter, final String str, final long j3, final long j4, final Function0 function0, Modifier modifier, String str2, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Modifier modifier2;
        int i10;
        int i11;
        String str3;
        int i12;
        Modifier modifier3;
        String str4;
        Modifier modifier4;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int i13;
        Composer composer2;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        String str5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(944735953);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(painter) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function0)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            i9 = i4 & 32;
            if (i9 != 0) {
                if ((196608 & i3) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 64;
                if (i11 != 0) {
                    i5 |= 1572864;
                    str3 = str2;
                } else {
                    str3 = str2;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(str3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                }
                if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
                    }
                    Alignment.Companion companion = Alignment.INSTANCE;
                    Alignment.Vertical verticalM16917i = companion.m16917i();
                    modifier4 = modifier3;
                    Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
                    composerMo14944y.mo14936q(2018539114);
                    Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5393k, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                        /* JADX INFO: renamed from: b */
                        public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                            Intrinsics.m151744j(composed, "$this$composed");
                            composer3.mo14936q(-760989790);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                            }
                            IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                            composer3.mo14936q(-2104082088);
                            Object objMo14909L = composer3.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composer3.mo14902E(objMo14909L);
                            }
                            composer3.mo14933n();
                            final Function0 function1 = function0;
                            Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m103676b() {
                                    function1.invoke();
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m103676b();
                                    return Unit.f175455a;
                                }
                            });
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return modifierM3945a;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    }, 1, null);
                    composerMo14944y.mo14933n();
                    Arrangement arrangement = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), verticalM16917i, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    i13 = i5;
                    composer2 = composerMo14944y;
                    ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion3, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
                    SpacersKt.m111131c(12, composer2, 6);
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(arrangement.m5027h(), companion.m16919k(), composer2, 0);
                    iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion3);
                    function0M19969a2 = companion2.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                    function2M19970b2 = companion2.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
                    composer2.mo14936q(689943095);
                    if (str4 != null) {
                        TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
                    }
                    composer2.mo14933n();
                    composer2.mo14926g();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str5 = str4;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                    str5 = str3;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier4;
                    final String str6 = str5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BooksImportScreenKt.m103657j(painter, str, j3, j4, function0, modifier5, str6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            modifier2 = modifier;
            i11 = i4 & 64;
            if (i11 != 0) {
                i5 |= 1572864;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(str3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
                }
                Alignment.Companion companion4 = Alignment.INSTANCE;
                Alignment.Vertical verticalM16917i2 = companion4.m16917i();
                modifier4 = modifier3;
                Modifier modifierM5393k2 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifierM5393k2, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103676b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103676b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Arrangement arrangement2 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(arrangement2.m5026g(), verticalM16917i2, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c2);
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                function0M19969a = companion5.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion5.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion5.m19973e());
                function2M19970b = companion5.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e3, companion5.m19972d());
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                Modifier.Companion companion6 = Modifier.INSTANCE;
                i13 = i5;
                composer2 = composerMo14944y;
                ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion6, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
                SpacersKt.m111131c(12, composer2, 6);
                MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement2.m5027h(), companion4.m16919k(), composer2, 0);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, companion6);
                function0M19969a2 = companion5.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5098a2, companion5.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion5.m19973e());
                function2M19970b2 = companion5.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e4, companion5.m19972d());
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
                composer2.mo14936q(689943095);
                if (str4 != null) {
                    TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
                }
                composer2.mo14933n();
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str5 = str4;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
                }
                Alignment.Companion companion7 = Alignment.INSTANCE;
                Alignment.Vertical verticalM16917i3 = companion7.m16917i();
                modifier4 = modifier3;
                Modifier modifierM5393k3 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifierM5393k3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103676b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103676b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Arrangement arrangement3 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(arrangement3.m5026g(), verticalM16917i3, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c3);
                ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                function0M19969a = companion8.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion8.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion8.m19973e());
                function2M19970b = companion8.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e5, companion8.m19972d());
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
                Modifier.Companion companion9 = Modifier.INSTANCE;
                i13 = i5;
                composer2 = composerMo14944y;
                ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion9, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
                SpacersKt.m111131c(12, composer2, 6);
                MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(arrangement3.m5027h(), companion7.m16919k(), composer2, 0);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, companion9);
                function0M19969a2 = companion8.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5098a3, companion8.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion8.m19973e());
                function2M19970b2 = companion8.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e6, companion8.m19972d());
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
                composer2.mo14936q(689943095);
                if (str4 != null) {
                    TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
                }
                composer2.mo14933n();
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str5 = str4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier4;
                final String str7 = str5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103657j(painter, str, j3, j4, function0, modifier6, str7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14941v(j4)) {
                i7 = C13781a.f101803n;
            } else {
                i7 = 1024;
            }
            i5 |= i7;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function0)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        i9 = i4 & 32;
        if (i9 != 0) {
            if ((196608 & i3) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
            i11 = i4 & 64;
            if (i11 != 0) {
                i5 |= 1572864;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(str3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
                }
                Alignment.Companion companion10 = Alignment.INSTANCE;
                Alignment.Vertical verticalM16917i4 = companion10.m16917i();
                modifier4 = modifier3;
                Modifier modifierM5393k4 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c4 = ComposedModifierKt.m16932c(modifierM5393k4, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103676b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103676b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Arrangement arrangement4 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(arrangement4.m5026g(), verticalM16917i4, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c4);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b4, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion11.m19972d());
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
                Modifier.Companion companion12 = Modifier.INSTANCE;
                i13 = i5;
                composer2 = composerMo14944y;
                ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion12, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
                SpacersKt.m111131c(12, composer2, 6);
                MeasurePolicy measurePolicyM5098a4 = ColumnKt.m5098a(arrangement4.m5027h(), companion10.m16919k(), composer2, 0);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
                Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, companion12);
                function0M19969a2 = companion11.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5098a4, companion11.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion11.m19973e());
                function2M19970b2 = companion11.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e8, companion11.m19972d());
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.f7322a;
                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
                composer2.mo14936q(689943095);
                if (str4 != null) {
                    TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
                }
                composer2.mo14933n();
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str5 = str4;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
                }
                Alignment.Companion companion13 = Alignment.INSTANCE;
                Alignment.Vertical verticalM16917i5 = companion13.m16917i();
                modifier4 = modifier3;
                Modifier modifierM5393k5 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c5 = ComposedModifierKt.m16932c(modifierM5393k5, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103676b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103676b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Arrangement arrangement5 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(arrangement5.m5026g(), verticalM16917i5, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c5);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b5, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e9, companion14.m19972d());
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.f7721a;
                Modifier.Companion companion15 = Modifier.INSTANCE;
                i13 = i5;
                composer2 = composerMo14944y;
                ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion15, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
                SpacersKt.m111131c(12, composer2, 6);
                MeasurePolicy measurePolicyM5098a5 = ColumnKt.m5098a(arrangement5.m5027h(), companion13.m16919k(), composer2, 0);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composer2.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composer2, companion15);
                function0M19969a2 = companion14.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5098a5, companion14.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d10, companion14.m19973e());
                function2M19970b2 = companion14.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e10, companion14.m19972d());
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.f7322a;
                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
                composer2.mo14936q(689943095);
                if (str4 != null) {
                    TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
                }
                composer2.mo14933n();
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str5 = str4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier4;
                final String str8 = str5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103657j(painter, str, j3, j4, function0, modifier7, str8, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        modifier2 = modifier;
        i11 = i4 & 64;
        if (i11 != 0) {
            i5 |= 1572864;
            str3 = str2;
        } else {
            str3 = str2;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(str3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
        }
        if ((i5 & 599187) == 599186) {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i11 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
            }
            Alignment.Companion companion16 = Alignment.INSTANCE;
            Alignment.Vertical verticalM16917i6 = companion16.m16917i();
            modifier4 = modifier3;
            Modifier modifierM5393k6 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c6 = ComposedModifierKt.m16932c(modifierM5393k6, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103676b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103676b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Arrangement arrangement6 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(arrangement6.m5026g(), verticalM16917i6, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c6);
            ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
            function0M19969a = companion17.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b6, companion17.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion17.m19973e());
            function2M19970b = companion17.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e11, companion17.m19972d());
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.f7721a;
            Modifier.Companion companion18 = Modifier.INSTANCE;
            i13 = i5;
            composer2 = composerMo14944y;
            ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion18, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
            SpacersKt.m111131c(12, composer2, 6);
            MeasurePolicy measurePolicyM5098a6 = ColumnKt.m5098a(arrangement6.m5027h(), companion16.m16919k(), composer2, 0);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d12 = composer2.mo14923d();
            Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composer2, companion18);
            function0M19969a2 = companion17.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5098a6, companion17.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d12, companion17.m19973e());
            function2M19970b2 = companion17.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e12, companion17.m19972d());
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.f7322a;
            TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
            composer2.mo14936q(689943095);
            if (str4 != null) {
                TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
            }
            composer2.mo14933n();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            str5 = str4;
        } else {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i11 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(944735953, i5, -1, "com.kursx.smartbook.imports.Button (BooksImportScreen.kt:252)");
            }
            Alignment.Companion companion19 = Alignment.INSTANCE;
            Alignment.Vertical verticalM16917i7 = companion19.m16917i();
            modifier4 = modifier3;
            Modifier modifierM5393k7 = PaddingKt.m5393k(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(8), 1, null);
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c7 = ComposedModifierKt.m16932c(modifierM5393k7, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103675b(Modifier composed, Composer composer3, int i14) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i14, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$Button-pAZo6Ak$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103676b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103676b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103675b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Arrangement arrangement7 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(arrangement7.m5026g(), verticalM16917i7, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
            Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM16932c7);
            ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion110.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b7, companion110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion110.m19973e());
            function2M19970b = companion110.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e13, companion110.m19972d());
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.f7721a;
            Modifier.Companion companion111 = Modifier.INSTANCE;
            i13 = i5;
            composer2 = composerMo14944y;
            ImageKt.m4091a(painter, str, SizeKt.m5474t(PaddingKt.m5391i(companion111, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, (i5 & 14) | 384 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 120);
            SpacersKt.m111131c(12, composer2, 6);
            MeasurePolicy measurePolicyM5098a7 = ColumnKt.m5098a(arrangement7.m5027h(), companion19.m16919k(), composer2, 0);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composer2.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composer2, companion111);
            function0M19969a2 = companion110.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5098a7, companion110.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion110.m19973e());
            function2M19970b2 = companion110.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e14, companion110.m19972d());
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.f7322a;
            TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j3, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 3) & 14, 0, 65534);
            composer2.mo14936q(689943095);
            if (str4 != null) {
                TextKt.m10467c(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null), composer2, (i13 >> 18) & 14, 0, 65534);
            }
            composer2.mo14933n();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            str5 = str4;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier8 = modifier4;
            final String str9 = str5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BooksImportScreenKt.m103657j(painter, str, j3, j4, function0, modifier8, str9, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m103657j(Painter painter, String str, long j3, long j4, Function0 function0, Modifier modifier, String str2, int i3, int i4, Composer composer, int i5) {
        m103656i(painter, str, j3, j4, function0, modifier, str2, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0127  */
    /* JADX WARN: Code duplicated, block: B:102:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0138  */
    /* JADX WARN: Code duplicated, block: B:110:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:118:0x016e  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:127:0x0201  */
    /* JADX WARN: Code duplicated, block: B:130:0x024c  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101 A[PHI: r1
      0x0101: PHI (r1v18 int) = (r1v1 int), (r1v4 int), (r1v5 int) binds: [B:85:0x00ff, B:92:0x010f, B:91:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0118  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f  */
    /* JADX INFO: renamed from: k */
    public static final void m103658k(final Painter searchPainter, final Painter arrowPainter, final long j3, final long j4, final long j5, final String hintText, final String searchText, final float f3, final Function1 onSearch, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final Modifier modifier2;
        int i13;
        Modifier modifier3;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        boolean z2;
        Object objMo14909L2;
        Object objMo14909L3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(searchPainter, "searchPainter");
        Intrinsics.m151744j(arrowPainter, "arrowPainter");
        Intrinsics.m151744j(hintText, "hintText");
        Intrinsics.m151744j(searchText, "searchText");
        Intrinsics.m151744j(onSearch, "onSearch");
        Composer composerMo14944y = composer.mo14944y(-911271018);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(searchPainter) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(arrowPainter) ? 32 : 16;
        }
        if ((i4 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14941v(j3) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(hintText)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(searchText)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            i11 = 100663296;
            if ((i4 & 256) == 0) {
                i5 |= i11;
            } else if ((100663296 & i3) == 0) {
                if (composerMo14944y.mo14911N(onSearch)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            }
            i12 = i4 & 512;
            if (i12 != 0) {
                if ((805306368 & i3) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i13 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i13 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i13;
                }
                if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
                    }
                    composerMo14944y.mo14936q(-1360107961);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    composerMo14944y.mo14933n();
                    String strM103661n = m103661n(mutableState);
                    TextFieldColors textFieldColorsM10377l = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                    composerMo14944y.mo14936q(-1360065733);
                    if ((i5 & 234881024) == 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z2 || objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
                    RoundedCornerShape roundedCornerShapeM6878c = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
                    Modifier modifier4 = modifier3;
                    Modifier modifierM5462h = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
                    composerMo14944y.mo14936q(-1360104682);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    composerMo14944y.mo14933n();
                    OutlinedTextFieldKt.m9870c(strM103661n, (Function1) objMo14909L3, modifierM5462h, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                        /* JADX INFO: renamed from: b */
                        public final void m103677b(Composer composer2, int i14) {
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                            }
                            TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m103677b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                        /* JADX INFO: renamed from: b */
                        public final void m103678b(Composer composer2, int i14) {
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                            }
                            ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m103678b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                        /* JADX INFO: renamed from: b */
                        public final void m103679b(Composer composer2, int i14) {
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                            }
                            if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                                Painter painter = arrowPainter;
                                String str = searchText;
                                Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                                final Function1 function1 = onSearch;
                                final MutableState mutableState2 = mutableState;
                                composer2.mo14936q(2018539114);
                                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                                    /* JADX INFO: renamed from: b */
                                    public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                        Intrinsics.m151744j(composed, "$this$composed");
                                        composer3.mo14936q(-760989790);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                        }
                                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                        composer3.mo14936q(-2104082088);
                                        Object objMo14909L4 = composer3.mo14909L();
                                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L4 = InteractionSourceKt.m4968a();
                                            composer3.mo14902E(objMo14909L4);
                                        }
                                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                        composer3.mo14933n();
                                        final Function1 function2 = function1;
                                        final MutableState mutableState3 = mutableState2;
                                        Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m103681b() {
                                                function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m103681b();
                                                return Unit.f175455a;
                                            }
                                        });
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                        composer3.mo14933n();
                                        return modifierM3945a;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    }
                                }, 1, null);
                                composer2.mo14933n();
                                ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m103679b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), false, null, keyboardOptions, keyboardActions, false, 0, 0, null, roundedCornerShapeM6878c, textFieldColorsM10377l, composerMo14944y, 918552624, 384, 248952);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                } else {
                    composerMo14944y.mo14930k();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BooksImportScreenKt.m103660m(searchPainter, arrowPainter, j3, j4, j5, hintText, searchText, f3, onSearch, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            modifier2 = modifier;
            if ((i5 & 306783379) == 306783378) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
                }
                composerMo14944y.mo14936q(-1360107961);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                String strM103661n2 = m103661n(mutableState);
                TextFieldColors textFieldColorsM10377l2 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
                KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                composerMo14944y.mo14936q(-1360065733);
                if ((i5 & 234881024) == 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                KeyboardActions keyboardActions2 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
                RoundedCornerShape roundedCornerShapeM6878c2 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
                Modifier modifier5 = modifier3;
                Modifier modifierM5462h2 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
                composerMo14944y.mo14936q(-1360104682);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                composerMo14944y.mo14933n();
                OutlinedTextFieldKt.m9870c(strM103661n2, (Function1) objMo14909L3, modifierM5462h2, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                    /* JADX INFO: renamed from: b */
                    public final void m103677b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                        }
                        TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103677b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                    /* JADX INFO: renamed from: b */
                    public final void m103678b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                        }
                        ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103678b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                    /* JADX INFO: renamed from: b */
                    public final void m103679b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                        }
                        if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                            Painter painter = arrowPainter;
                            String str = searchText;
                            Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                            final Function1 function1 = onSearch;
                            final MutableState mutableState2 = mutableState;
                            composer2.mo14936q(2018539114);
                            Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                                /* JADX INFO: renamed from: b */
                                public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                    Intrinsics.m151744j(composed, "$this$composed");
                                    composer3.mo14936q(-760989790);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                    }
                                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                    composer3.mo14936q(-2104082088);
                                    Object objMo14909L4 = composer3.mo14909L();
                                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = InteractionSourceKt.m4968a();
                                        composer3.mo14902E(objMo14909L4);
                                    }
                                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                    composer3.mo14933n();
                                    final Function1 function2 = function1;
                                    final MutableState mutableState3 = mutableState2;
                                    Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m103681b() {
                                            function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m103681b();
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    composer3.mo14933n();
                                    return modifierM3945a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                }
                            }, 1, null);
                            composer2.mo14933n();
                            ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103679b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), false, null, keyboardOptions2, keyboardActions2, false, 0, 0, null, roundedCornerShapeM6878c2, textFieldColorsM10377l2, composerMo14944y, 918552624, 384, 248952);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier5;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
                }
                composerMo14944y.mo14936q(-1360107961);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                String strM103661n3 = m103661n(mutableState);
                TextFieldColors textFieldColorsM10377l3 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
                KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                composerMo14944y.mo14936q(-1360065733);
                if ((i5 & 234881024) == 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                KeyboardActions keyboardActions3 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
                RoundedCornerShape roundedCornerShapeM6878c3 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
                Modifier modifier6 = modifier3;
                Modifier modifierM5462h3 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
                composerMo14944y.mo14936q(-1360104682);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                composerMo14944y.mo14933n();
                OutlinedTextFieldKt.m9870c(strM103661n3, (Function1) objMo14909L3, modifierM5462h3, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                    /* JADX INFO: renamed from: b */
                    public final void m103677b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                        }
                        TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103677b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                    /* JADX INFO: renamed from: b */
                    public final void m103678b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                        }
                        ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103678b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                    /* JADX INFO: renamed from: b */
                    public final void m103679b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                        }
                        if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                            Painter painter = arrowPainter;
                            String str = searchText;
                            Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                            final Function1 function1 = onSearch;
                            final MutableState mutableState2 = mutableState;
                            composer2.mo14936q(2018539114);
                            Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                                /* JADX INFO: renamed from: b */
                                public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                    Intrinsics.m151744j(composed, "$this$composed");
                                    composer3.mo14936q(-760989790);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                    }
                                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                    composer3.mo14936q(-2104082088);
                                    Object objMo14909L4 = composer3.mo14909L();
                                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = InteractionSourceKt.m4968a();
                                        composer3.mo14902E(objMo14909L4);
                                    }
                                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                    composer3.mo14933n();
                                    final Function1 function2 = function1;
                                    final MutableState mutableState3 = mutableState2;
                                    Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m103681b() {
                                            function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m103681b();
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    composer3.mo14933n();
                                    return modifierM3945a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                }
                            }, 1, null);
                            composer2.mo14933n();
                            ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103679b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), false, null, keyboardOptions3, keyboardActions3, false, 0, 0, null, roundedCornerShapeM6878c3, textFieldColorsM10377l3, composerMo14944y, 918552624, 384, 248952);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103660m(searchPainter, arrowPainter, j3, j4, j5, hintText, searchText, f3, onSearch, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14941v(j4)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14941v(j5)) {
                i7 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i7 = Segment.SIZE;
            }
            i5 |= i7;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(hintText)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i5 |= i8;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(searchText)) {
                i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i5 |= i10;
        }
        i11 = 100663296;
        if ((i4 & 256) == 0) {
            i5 |= i11;
        } else if ((100663296 & i3) == 0) {
            if (composerMo14944y.mo14911N(onSearch)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i5 |= i11;
        }
        i12 = i4 & 512;
        if (i12 != 0) {
            if ((805306368 & i3) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i13 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i13 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i13;
            }
            if ((i5 & 306783379) == 306783378) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
                }
                composerMo14944y.mo14936q(-1360107961);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                String strM103661n4 = m103661n(mutableState);
                TextFieldColors textFieldColorsM10377l4 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
                KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                composerMo14944y.mo14936q(-1360065733);
                if ((i5 & 234881024) == 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                KeyboardActions keyboardActions4 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
                RoundedCornerShape roundedCornerShapeM6878c4 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
                Modifier modifier7 = modifier3;
                Modifier modifierM5462h4 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
                composerMo14944y.mo14936q(-1360104682);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                composerMo14944y.mo14933n();
                OutlinedTextFieldKt.m9870c(strM103661n4, (Function1) objMo14909L3, modifierM5462h4, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                    /* JADX INFO: renamed from: b */
                    public final void m103677b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                        }
                        TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103677b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                    /* JADX INFO: renamed from: b */
                    public final void m103678b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                        }
                        ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103678b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                    /* JADX INFO: renamed from: b */
                    public final void m103679b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                        }
                        if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                            Painter painter = arrowPainter;
                            String str = searchText;
                            Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                            final Function1 function1 = onSearch;
                            final MutableState mutableState2 = mutableState;
                            composer2.mo14936q(2018539114);
                            Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                                /* JADX INFO: renamed from: b */
                                public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                    Intrinsics.m151744j(composed, "$this$composed");
                                    composer3.mo14936q(-760989790);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                    }
                                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                    composer3.mo14936q(-2104082088);
                                    Object objMo14909L4 = composer3.mo14909L();
                                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = InteractionSourceKt.m4968a();
                                        composer3.mo14902E(objMo14909L4);
                                    }
                                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                    composer3.mo14933n();
                                    final Function1 function2 = function1;
                                    final MutableState mutableState3 = mutableState2;
                                    Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m103681b() {
                                            function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m103681b();
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    composer3.mo14933n();
                                    return modifierM3945a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                }
                            }, 1, null);
                            composer2.mo14933n();
                            ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103679b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), false, null, keyboardOptions4, keyboardActions4, false, 0, 0, null, roundedCornerShapeM6878c4, textFieldColorsM10377l4, composerMo14944y, 918552624, 384, 248952);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier7;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
                }
                composerMo14944y.mo14936q(-1360107961);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                String strM103661n5 = m103661n(mutableState);
                TextFieldColors textFieldColorsM10377l5 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
                KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                composerMo14944y.mo14936q(-1360065733);
                if ((i5 & 234881024) == 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                KeyboardActions keyboardActions5 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
                RoundedCornerShape roundedCornerShapeM6878c5 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
                Modifier modifier8 = modifier3;
                Modifier modifierM5462h5 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
                composerMo14944y.mo14936q(-1360104682);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                composerMo14944y.mo14933n();
                OutlinedTextFieldKt.m9870c(strM103661n5, (Function1) objMo14909L3, modifierM5462h5, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                    /* JADX INFO: renamed from: b */
                    public final void m103677b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                        }
                        TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103677b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                    /* JADX INFO: renamed from: b */
                    public final void m103678b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                        }
                        ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103678b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                    /* JADX INFO: renamed from: b */
                    public final void m103679b(Composer composer2, int i14) {
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                        }
                        if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                            Painter painter = arrowPainter;
                            String str = searchText;
                            Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                            final Function1 function1 = onSearch;
                            final MutableState mutableState2 = mutableState;
                            composer2.mo14936q(2018539114);
                            Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                                /* JADX INFO: renamed from: b */
                                public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                    Intrinsics.m151744j(composed, "$this$composed");
                                    composer3.mo14936q(-760989790);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                    }
                                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                    composer3.mo14936q(-2104082088);
                                    Object objMo14909L4 = composer3.mo14909L();
                                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = InteractionSourceKt.m4968a();
                                        composer3.mo14902E(objMo14909L4);
                                    }
                                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                    composer3.mo14933n();
                                    final Function1 function2 = function1;
                                    final MutableState mutableState3 = mutableState2;
                                    Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m103681b() {
                                            function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m103681b();
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    composer3.mo14933n();
                                    return modifierM3945a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                }
                            }, 1, null);
                            composer2.mo14933n();
                            ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103679b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), false, null, keyboardOptions5, keyboardActions5, false, 0, 0, null, roundedCornerShapeM6878c5, textFieldColorsM10377l5, composerMo14944y, 918552624, 384, 248952);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier8;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103660m(searchPainter, arrowPainter, j3, j4, j5, hintText, searchText, f3, onSearch, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        modifier2 = modifier;
        if ((i5 & 306783379) == 306783378) {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
            }
            composerMo14944y.mo14936q(-1360107961);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            String strM103661n6 = m103661n(mutableState);
            TextFieldColors textFieldColorsM10377l6 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
            KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
            composerMo14944y.mo14936q(-1360065733);
            if ((i5 & 234881024) == 67108864) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            KeyboardActions keyboardActions6 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
            RoundedCornerShape roundedCornerShapeM6878c6 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
            Modifier modifier9 = modifier3;
            Modifier modifierM5462h6 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
            composerMo14944y.mo14936q(-1360104682);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            composerMo14944y.mo14933n();
            OutlinedTextFieldKt.m9870c(strM103661n6, (Function1) objMo14909L3, modifierM5462h6, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                /* JADX INFO: renamed from: b */
                public final void m103677b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                    }
                    TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103677b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                /* JADX INFO: renamed from: b */
                public final void m103678b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                    }
                    ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103678b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                /* JADX INFO: renamed from: b */
                public final void m103679b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                    }
                    if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                        Painter painter = arrowPainter;
                        String str = searchText;
                        Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                        final Function1 function1 = onSearch;
                        final MutableState mutableState2 = mutableState;
                        composer2.mo14936q(2018539114);
                        Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                            /* JADX INFO: renamed from: b */
                            public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                Intrinsics.m151744j(composed, "$this$composed");
                                composer3.mo14936q(-760989790);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                }
                                IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                composer3.mo14936q(-2104082088);
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = InteractionSourceKt.m4968a();
                                    composer3.mo14902E(objMo14909L4);
                                }
                                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                composer3.mo14933n();
                                final Function1 function2 = function1;
                                final MutableState mutableState3 = mutableState2;
                                Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m103681b() {
                                        function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m103681b();
                                        return Unit.f175455a;
                                    }
                                });
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                composer3.mo14933n();
                                return modifierM3945a;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                            }
                        }, 1, null);
                        composer2.mo14933n();
                        ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103679b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), false, null, keyboardOptions6, keyboardActions6, false, 0, 0, null, roundedCornerShapeM6878c6, textFieldColorsM10377l6, composerMo14944y, 918552624, 384, 248952);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier9;
        } else {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-911271018, i5, -1, "com.kursx.smartbook.imports.SearchField (BooksImportScreen.kt:325)");
            }
            composerMo14944y.mo14936q(-1360107961);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e("", null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            String strM103661n7 = m103661n(mutableState);
            TextFieldColors textFieldColorsM10377l7 = TextFieldDefaults.f14932a.m10377l(0L, 0L, 0L, 0L, 0L, j4, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, ((i5 << 6) & 458752) | ((i5 << 12) & 3670016), 0, 48, 2097055);
            KeyboardOptions keyboardOptions7 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
            composerMo14944y.mo14936q(-1360065733);
            if ((i5 & 234881024) == 67108864) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.imports.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103663p(onSearch, mutableState, (KeyboardActionScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            KeyboardActions keyboardActions7 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L2, null, 47, null);
            RoundedCornerShape roundedCornerShapeM6878c7 = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
            Modifier modifier10 = modifier3;
            Modifier modifierM5462h7 = SizeKt.m5462h(SizeKt.m5463i(modifier3, f3), 0.0f, 1, null);
            composerMo14944y.mo14936q(-1360104682);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.imports.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BooksImportScreenKt.m103659l(mutableState, (String) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            composerMo14944y.mo14933n();
            OutlinedTextFieldKt.m9870c(strM103661n7, (Function1) objMo14909L3, modifierM5462h7, false, false, null, null, ComposableLambdaKt.m16516e(-2133787715, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$3
                /* JADX INFO: renamed from: b */
                public final void m103677b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2133787715, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:336)");
                    }
                    TextKt.m10467c(hintText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 0, 0, 65534);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103677b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1870090690, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$4
                /* JADX INFO: renamed from: b */
                public final void m103678b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1870090690, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:345)");
                    }
                    ImageKt.m4091a(searchPainter, hintText, SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(24)), null, null, 0.0f, null, composer2, 384, 120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103678b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1606393665, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5
                /* JADX INFO: renamed from: b */
                public final void m103679b(Composer composer2, int i14) {
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1606393665, i14, -1, "com.kursx.smartbook.imports.SearchField.<anonymous> (BooksImportScreen.kt:354)");
                    }
                    if (BooksImportScreenKt.m103661n(mutableState).length() > 0) {
                        Painter painter = arrowPainter;
                        String str = searchText;
                        Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(Modifier.INSTANCE, C1840Dp.m23553h(1)), C1840Dp.m23553h(48));
                        final Function1 function1 = onSearch;
                        final MutableState mutableState2 = mutableState;
                        composer2.mo14936q(2018539114);
                        Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1
                            /* JADX INFO: renamed from: b */
                            public final Modifier m103680b(Modifier composed, Composer composer3, int i15) {
                                Intrinsics.m151744j(composed, "$this$composed");
                                composer3.mo14936q(-760989790);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-760989790, i15, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                                }
                                IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                                composer3.mo14936q(-2104082088);
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = InteractionSourceKt.m4968a();
                                    composer3.mo14902E(objMo14909L4);
                                }
                                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L4;
                                composer3.mo14933n();
                                final Function1 function2 = function1;
                                final MutableState mutableState3 = mutableState2;
                                Modifier modifierM3945a = ClickableKt.m3945a(composed, mutableInteractionSource, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SearchField$5$invoke$$inlined$clickable$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m103681b() {
                                        function2.invoke(BooksImportScreenKt.m103661n(mutableState3));
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m103681b();
                                        return Unit.f175455a;
                                    }
                                });
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                composer3.mo14933n();
                                return modifierM3945a;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m103680b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                            }
                        }, 1, null);
                        composer2.mo14933n();
                        ImageKt.m4091a(painter, str, modifierM16932c, null, null, 0.0f, null, composer2, 0, 120);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103679b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), false, null, keyboardOptions7, keyboardActions7, false, 0, 0, null, roundedCornerShapeM6878c7, textFieldColorsM10377l7, composerMo14944y, 918552624, 384, 248952);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier10;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BooksImportScreenKt.m103660m(searchPainter, arrowPainter, j3, j4, j5, hintText, searchText, f3, onSearch, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m103659l(MutableState mutableState, String it) {
        Intrinsics.m151744j(it, "it");
        m103662o(mutableState, it);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m103660m(Painter painter, Painter painter2, long j3, long j4, long j5, String str, String str2, float f3, Function1 function1, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103658k(painter, painter2, j3, j4, j5, str, str2, f3, function1, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final String m103661n(MutableState mutableState) {
        return (String) mutableState.getValue();
    }

    /* JADX INFO: renamed from: o */
    private static final void m103662o(MutableState mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m103663p(Function1 function1, MutableState mutableState, KeyboardActionScope KeyboardActions) {
        Intrinsics.m151744j(KeyboardActions, "$this$KeyboardActions");
        function1.invoke(m103661n(mutableState));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public static final void m103664q(final String str, final long j3, final long j4, final Function0 function0, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1020045608);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14941v(j4) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? C13781a.f101803n : 1024;
        }
        int i6 = i4 & 16;
        if (i6 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1020045608, i5, -1, "com.kursx.smartbook.imports.SiteButton (BooksImportScreen.kt:298)");
                }
                TextStyle textStyle = new TextStyle(j3, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null);
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103682b(Modifier composed, Composer composer2, int i7) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer2.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer2.mo14936q(-2104082088);
                        Object objMo14909L = composer2.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer2.mo14902E(objMo14909L);
                        }
                        composer2.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103683b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103683b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103682b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                float f3 = 12;
                float f4 = 5;
                TextKt.m10467c(str, PaddingKt.m5394l(BackgroundKt.m3851a(modifierM16932c, j4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE))), C1840Dp.m23553h(f3), C1840Dp.m23553h(f4), C1840Dp.m23553h(f3), C1840Dp.m23553h(f4)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composerMo14944y, i5 & 14, 0, 65532);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BooksImportScreenKt.m103665r(str, j3, j4, function0, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) == 9362) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1020045608, i5, -1, "com.kursx.smartbook.imports.SiteButton (BooksImportScreen.kt:298)");
            }
            TextStyle textStyle2 = new TextStyle(j3, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null);
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103682b(Modifier composed, Composer composer2, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer2.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer2.mo14936q(-2104082088);
                    Object objMo14909L = composer2.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer2.mo14902E(objMo14909L);
                    }
                    composer2.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103683b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103683b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103682b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            float f5 = 12;
            float f6 = 5;
            TextKt.m10467c(str, PaddingKt.m5394l(BackgroundKt.m3851a(modifierM16932c2, j4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE))), C1840Dp.m23553h(f5), C1840Dp.m23553h(f6), C1840Dp.m23553h(f5), C1840Dp.m23553h(f6)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, composerMo14944y, i5 & 14, 0, 65532);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1020045608, i5, -1, "com.kursx.smartbook.imports.SiteButton (BooksImportScreen.kt:298)");
            }
            TextStyle textStyle3 = new TextStyle(j3, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(22), null, null, null, 0, 0, null, 16646140, null);
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103682b(Modifier composed, Composer composer2, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer2.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer2.mo14936q(-2104082088);
                    Object objMo14909L = composer2.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer2.mo14902E(objMo14909L);
                    }
                    composer2.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$SiteButton-DTcfvLk$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103683b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103683b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103682b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            float f7 = 12;
            float f8 = 5;
            TextKt.m10467c(str, PaddingKt.m5394l(BackgroundKt.m3851a(modifierM16932c3, j4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE))), C1840Dp.m23553h(f7), C1840Dp.m23553h(f8), C1840Dp.m23553h(f7), C1840Dp.m23553h(f8)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle3, composerMo14944y, i5 & 14, 0, 65532);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.imports.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BooksImportScreenKt.m103665r(str, j3, j4, function0, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m103665r(String str, long j3, long j4, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103664q(str, j3, j4, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
