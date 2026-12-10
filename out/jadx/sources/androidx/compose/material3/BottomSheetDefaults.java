package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.ScrimTokens;
import androidx.compose.material3.tokens.SheetBottomTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0014\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0019\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m150671d2 = {"Landroidx/compose/material3/BottomSheetDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "width", "height", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "", "a", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Shape;JLandroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "Elevation", "g", "SheetPeekHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "SheetMaxWidth", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "ExpandedShape", "(Landroidx/compose/runtime/Composer;I)J", "ContainerColor", "e", "ScrimColor", "Landroidx/compose/foundation/layout/WindowInsets;", "h", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class BottomSheetDefaults {

    /* JADX INFO: renamed from: a */
    public static final BottomSheetDefaults f16226a = new BottomSheetDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Elevation = SheetBottomTokens.f24121a.m14599f();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float SheetPeekHeight = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float SheetMaxWidth = C1840Dp.m23553h(640);

    private BottomSheetDefaults() {
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1 A[PHI: r9 r10 r11 r12 r13
      0x00d1: PHI (r9v10 androidx.compose.ui.Modifier) = (r9v4 androidx.compose.ui.Modifier), (r9v3 androidx.compose.ui.Modifier), (r9v3 androidx.compose.ui.Modifier) binds: [B:86:0x0105, B:72:0x00ce, B:73:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r10v18 int) = (r10v13 int), (r10v19 int), (r10v20 int) binds: [B:86:0x0105, B:72:0x00ce, B:73:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r11v11 float) = (r11v3 float), (r11v2 float), (r11v2 float) binds: [B:86:0x0105, B:72:0x00ce, B:73:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r12v10 float) = (r12v7 float), (r12v6 float), (r12v6 float) binds: [B:86:0x0105, B:72:0x00ce, B:73:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r13v15 androidx.compose.ui.graphics.Shape) = 
      (r13v7 androidx.compose.ui.graphics.Shape)
      (r13v6 androidx.compose.ui.graphics.Shape)
      (r13v6 androidx.compose.ui.graphics.Shape)
     binds: [B:86:0x0105, B:72:0x00ce, B:73:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:93:0x014b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0153  */
    /* JADX WARN: Code duplicated, block: B:98:0x0192  */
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
    public final void m10904a(Modifier modifier, float f3, float f4, Shape shape, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float fM14598e;
        int i6;
        float fM14597d;
        int i7;
        Shape extraLarge;
        long j4;
        int i8;
        long jM11251g;
        Modifier modifier3;
        final float f5;
        final float f6;
        Shape shape2;
        final String strM13855a;
        boolean zMo14935p;
        Object objMo14909L;
        final float f7;
        final long j5;
        final Modifier modifier4;
        final float f8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        Composer composerMo14944y = composer.mo14944y(-1364277227);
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
                fM14598e = f3;
                i5 |= composerMo14944y.mo14939t(fM14598e) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    fM14597d = f4;
                    if (composerMo14944y.mo14939t(fM14597d)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        extraLarge = shape;
                        int i12 = composerMo14944y.mo14935p(extraLarge) ? C13781a.f101803n : 1024;
                        i5 |= i12;
                    } else {
                        extraLarge = shape;
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i9;
                    } else {
                        j4 = j3;
                    }
                    i9 = Segment.SIZE;
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            fM14598e = SheetBottomTokens.f24121a.m14598e();
                        }
                        if (i6 != 0) {
                            fM14597d = SheetBottomTokens.f24121a.m14597d();
                        }
                        if ((i4 & 8) != 0) {
                            i8 = 6;
                            i5 &= -7169;
                            extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                        } else {
                            i8 = 6;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                            modifier3 = modifier2;
                            f5 = fM14598e;
                            f6 = fM14597d;
                            shape2 = extraLarge;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                        }
                        Strings.Companion companion = Strings.INSTANCE;
                        strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                        Modifier modifierM5393k = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                        zMo14935p = composerMo14944y.mo14935p(strM13855a);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10912b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        int i13 = i5 >> 6;
                        SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10913b(Composer composer2, int i14) {
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1039573072, i14, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                                }
                                BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10913b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i13 & 896), 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        f7 = f6;
                        extraLarge = shape2;
                        j5 = jM11251g;
                        modifier4 = modifier3;
                        f8 = f5;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                    }
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                    jM11251g = j4;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                    }
                    Strings.Companion companion2 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                    Modifier modifierM5393k2 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                    zMo14935p = composerMo14944y.mo14935p(strM13855a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10912b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10912b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    int i14 = i5 >> 6;
                    SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k2, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10913b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1039573072, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                            }
                            BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10913b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i14 & 896), 120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f7 = f6;
                    extraLarge = shape2;
                    j5 = jM11251g;
                    modifier4 = modifier3;
                    f8 = f5;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                    f8 = fM14598e;
                    f7 = fM14597d;
                    j5 = j4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Shape shape3 = extraLarge;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10914b(Composer composer2, int i15) {
                            this.f16233g.m10904a(modifier4, f8, f7, shape3, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10914b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            fM14597d = f4;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    extraLarge = shape;
                    if (composerMo14944y.mo14935p(extraLarge)) {
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                Strings.Companion companion3 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                Modifier modifierM5393k3 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                int i15 = i5 >> 6;
                SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k3, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10913b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1039573072, i16, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10913b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i15 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f7 = f6;
                extraLarge = shape2;
                j5 = jM11251g;
                modifier4 = modifier3;
                f8 = f5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                Strings.Companion companion4 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                Modifier modifierM5393k4 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                int i16 = i5 >> 6;
                SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k4, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10913b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1039573072, i17, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10913b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i16 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f7 = f6;
                extraLarge = shape2;
                j5 = jM11251g;
                modifier4 = modifier3;
                f8 = f5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Shape shape4 = extraLarge;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10914b(Composer composer2, int i17) {
                        this.f16233g.m10904a(modifier4, f8, f7, shape4, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10914b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        fM14598e = f3;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                fM14597d = f4;
                if (composerMo14944y.mo14939t(fM14597d)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    extraLarge = shape;
                    if (composerMo14944y.mo14935p(extraLarge)) {
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                Strings.Companion companion5 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                Modifier modifierM5393k5 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                int i17 = i5 >> 6;
                SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k5, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10913b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1039573072, i18, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10913b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i17 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f7 = f6;
                extraLarge = shape2;
                j5 = jM11251g;
                modifier4 = modifier3;
                f8 = f5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        fM14598e = SheetBottomTokens.f24121a.m14598e();
                    }
                    if (i6 != 0) {
                        fM14597d = SheetBottomTokens.f24121a.m14597d();
                    }
                    if ((i4 & 8) != 0) {
                        i8 = 6;
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                    } else {
                        i8 = 6;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                    } else {
                        modifier3 = modifier2;
                        f5 = fM14598e;
                        f6 = fM14597d;
                        shape2 = extraLarge;
                        jM11251g = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                Strings.Companion companion6 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
                Modifier modifierM5393k6 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10912b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                int i18 = i5 >> 6;
                SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k6, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10913b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1039573072, i19, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10913b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i18 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f7 = f6;
                extraLarge = shape2;
                j5 = jM11251g;
                modifier4 = modifier3;
                f8 = f5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Shape shape5 = extraLarge;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10914b(Composer composer2, int i19) {
                        this.f16233g.m10904a(modifier4, f8, f7, shape5, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10914b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        fM14597d = f4;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                extraLarge = shape;
                if (composerMo14944y.mo14935p(extraLarge)) {
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            i5 |= i12;
        } else {
            extraLarge = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            i9 = Segment.SIZE;
            i5 |= i9;
        } else {
            j4 = j3;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    fM14598e = SheetBottomTokens.f24121a.m14598e();
                }
                if (i6 != 0) {
                    fM14597d = SheetBottomTokens.f24121a.m14597d();
                }
                if ((i4 & 8) != 0) {
                    i8 = 6;
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                } else {
                    i8 = 6;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                } else {
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                    jM11251g = j4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    fM14598e = SheetBottomTokens.f24121a.m14598e();
                }
                if (i6 != 0) {
                    fM14597d = SheetBottomTokens.f24121a.m14597d();
                }
                if ((i4 & 8) != 0) {
                    i8 = 6;
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                } else {
                    i8 = 6;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                } else {
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                    jM11251g = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
            }
            Strings.Companion companion7 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
            Modifier modifierM5393k7 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
            zMo14935p = composerMo14944y.mo14935p(strM13855a);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10912b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10912b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            int i19 = i5 >> 6;
            SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k7, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10913b(Composer composer2, int i110) {
                    if ((i110 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1039573072, i110, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                    }
                    BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10913b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i19 & 896), 120);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f7 = f6;
            extraLarge = shape2;
            j5 = jM11251g;
            modifier4 = modifier3;
            f8 = f5;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    fM14598e = SheetBottomTokens.f24121a.m14598e();
                }
                if (i6 != 0) {
                    fM14597d = SheetBottomTokens.f24121a.m14597d();
                }
                if ((i4 & 8) != 0) {
                    i8 = 6;
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                } else {
                    i8 = 6;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                } else {
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                    jM11251g = j4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    fM14598e = SheetBottomTokens.f24121a.m14598e();
                }
                if (i6 != 0) {
                    fM14597d = SheetBottomTokens.f24121a.m14597d();
                }
                if ((i4 & 8) != 0) {
                    i8 = 6;
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, 6).getExtraLarge();
                } else {
                    i8 = 6;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14596c(), composerMo14944y, i8);
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                } else {
                    modifier3 = modifier2;
                    f5 = fM14598e;
                    f6 = fM14597d;
                    shape2 = extraLarge;
                    jM11251g = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1364277227, i5, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
            }
            Strings.Companion companion8 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19627c), composerMo14944y, 0);
            Modifier modifierM5393k8 = PaddingKt.m5393k(modifier3, 0.0f, SheetDefaultsKt.f20171a, 1, null);
            zMo14935p = composerMo14944y.mo14935p(strM13855a);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10912b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10912b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10912b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            int i110 = i5 >> 6;
            SurfaceKt.m12940a(SemanticsModifierKt.m21748d(modifierM5393k8, false, (Function1) objMo14909L, 1, null), shape2, jM11251g, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1039573072, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10913b(Composer composer2, int i111) {
                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1039573072, i111, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
                    }
                    BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, f5, f6), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10913b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i110 & 896), 120);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f7 = f6;
            extraLarge = shape2;
            j5 = jM11251g;
            modifier4 = modifier3;
            f8 = f5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Shape shape6 = extraLarge;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10914b(Composer composer2, int i111) {
                    this.f16233g.m10904a(modifier4, f8, f7, shape6, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10914b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m10905b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(433375448, i3, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:299)");
        }
        long jM11251g = ColorSchemeKt.m11251g(SheetBottomTokens.f24121a.m14594a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: c */
    public final float m10906c() {
        return Elevation;
    }

    /* JADX INFO: renamed from: d */
    public final Shape m10907d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1683783414, i3, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:295)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(SheetBottomTokens.f24121a.m14595b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: e */
    public final long m10908e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2040719176, i3, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:306)");
        }
        long jM17826l = Color.m17826l(ColorSchemeKt.m11251g(ScrimTokens.f24046a.m14575a(), composer, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }

    /* JADX INFO: renamed from: f */
    public final float m10909f() {
        return SheetMaxWidth;
    }

    /* JADX INFO: renamed from: g */
    public final float m10910g() {
        return SheetPeekHeight;
    }

    /* JADX INFO: renamed from: h */
    public final WindowInsets m10911h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-511309409, i3, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:316)");
        }
        WindowInsets windowInsetsM5558h = WindowInsetsKt.m5558h(WindowInsets_androidKt.m5658b(WindowInsets.INSTANCE, composer, 6), WindowInsetsSides.INSTANCE.m5641e());
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5558h;
    }
}
