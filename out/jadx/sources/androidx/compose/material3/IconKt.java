package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.IconButtonTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.PainterModifierKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.painter.BitmapPainter;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a8\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a8\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0016\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "imageVector", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "tint", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "bitmap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "c", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/ColorProducer;", "a", "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/graphics/ColorProducer;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/painter/Painter;)Landroidx/compose/ui/Modifier;", "e", "Landroidx/compose/ui/geometry/Size;", "", "g", "(J)Z", "Landroidx/compose/ui/Modifier;", "DefaultIconSizeModifier", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconKt {

    /* JADX INFO: renamed from: a */
    private static final Modifier f18253a = SizeKt.m5474t(Modifier.INSTANCE, IconButtonTokens.f23435a.m14308a());

    /* JADX INFO: renamed from: a */
    public static final void m11888a(final Painter painter, final ColorProducer colorProducer, final String str, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifierM21748d;
        Composer composerMo14944y = composer.mo14944y(1755070997);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(painter) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(colorProducer) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(str) ? 256 : 128;
        }
        int i6 = i4 & 8;
        if (i6 != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1755070997, i5, -1, "androidx.compose.material3.Icon (Icon.kt:191)");
            }
            composerMo14944y.mo14936q(-2144829472);
            if (str != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean z2 = (i5 & 896) == 256;
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11901b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11901b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L, 1, null);
            } else {
                modifierM21748d = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            Modifier modifierM11893f = m11893f(GraphicsLayerModifierKt.m17912d(modifier), painter);
            boolean zMo14911N = composerMo14944y.mo14911N(painter) | composerMo14944y.mo14911N(colorProducer);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11898b(DrawScope drawScope) {
                        ColorFilter colorFilterM17845b;
                        Painter painter2 = painter;
                        ColorProducer colorProducer2 = colorProducer;
                        long jMo18415b = drawScope.mo18415b();
                        if (colorProducer2 != null) {
                            colorFilterM17845b = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, colorProducer2.mo9527a(), 0, 2, null);
                        } else {
                            colorFilterM17845b = null;
                        }
                        Painter.m18751h(painter2, drawScope, jMo18415b, 0.0f, colorFilterM17845b, 2, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11898b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            BoxKt.m5073a(DrawModifierKt.m17138b(modifierM11893f, (Function1) objMo14909L2).mo2732j0(modifierM21748d), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11899b(Composer composer2, int i7) {
                    IconKt.m11888a(painter, colorProducer, str, modifier2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11899b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m11889b(final ImageBitmap imageBitmap, final String str, Modifier modifier, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        final long j4;
        Modifier modifier3;
        int i6;
        Modifier modifier4;
        long value;
        boolean zMo14935p;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1092052280);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(imageBitmap) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    j4 = j3;
                    int i8 = composerMo14944y.mo14941v(j4) ? C13781a.f101803n : 1024;
                    i5 |= i8;
                } else {
                    j4 = j3;
                }
                i5 |= i8;
            } else {
                j4 = j3;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i6 = i5 & (-7169);
                        modifier4 = modifier3;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        i6 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1092052280, i6, -1, "androidx.compose.material3.Icon (Icon.kt:106)");
                    }
                    zMo14935p = composerMo14944y.mo14935p(imageBitmap);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        BitmapPainter bitmapPainter = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                        composerMo14944y.mo14902E(bitmapPainter);
                        objMo14909L = bitmapPainter;
                    }
                    m11890c((BitmapPainter) objMo14909L, str, modifier4, value, composerMo14944y, i6 & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    j4 = value;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    i6 = i5;
                    modifier4 = modifier2;
                }
                value = j4;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1092052280, i6, -1, "androidx.compose.material3.Icon (Icon.kt:106)");
                }
                zMo14935p = composerMo14944y.mo14935p(imageBitmap);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    BitmapPainter bitmapPainter2 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                    composerMo14944y.mo14902E(bitmapPainter2);
                    objMo14909L = bitmapPainter2;
                } else {
                    BitmapPainter bitmapPainter3 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                    composerMo14944y.mo14902E(bitmapPainter3);
                    objMo14909L = bitmapPainter3;
                }
                m11890c((BitmapPainter) objMo14909L, str, modifier4, value, composerMo14944y, i6 & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                j4 = value;
            } else {
                composerMo14944y.mo14930k();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11896b(Composer composer2, int i9) {
                        IconKt.m11889b(imageBitmap, str, modifier2, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11896b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                }
                i5 |= i8;
            } else {
                j4 = j3;
            }
            i5 |= i8;
        } else {
            j4 = j3;
        }
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i6 = i5 & (-7169);
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    i6 = i5;
                    modifier4 = modifier3;
                    value = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i6 = i5 & (-7169);
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    i6 = i5;
                    modifier4 = modifier3;
                    value = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1092052280, i6, -1, "androidx.compose.material3.Icon (Icon.kt:106)");
            }
            zMo14935p = composerMo14944y.mo14935p(imageBitmap);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                BitmapPainter bitmapPainter4 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                composerMo14944y.mo14902E(bitmapPainter4);
                objMo14909L = bitmapPainter4;
            } else {
                BitmapPainter bitmapPainter5 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                composerMo14944y.mo14902E(bitmapPainter5);
                objMo14909L = bitmapPainter5;
            }
            m11890c((BitmapPainter) objMo14909L, str, modifier4, value, composerMo14944y, i6 & 8176, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            j4 = value;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i6 = i5 & (-7169);
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    i6 = i5;
                    modifier4 = modifier3;
                    value = j4;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i6 = i5 & (-7169);
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    i6 = i5;
                    modifier4 = modifier3;
                    value = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1092052280, i6, -1, "androidx.compose.material3.Icon (Icon.kt:106)");
            }
            zMo14935p = composerMo14944y.mo14935p(imageBitmap);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                BitmapPainter bitmapPainter6 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                composerMo14944y.mo14902E(bitmapPainter6);
                objMo14909L = bitmapPainter6;
            } else {
                BitmapPainter bitmapPainter7 = new BitmapPainter(imageBitmap, 0L, 0L, 6, null);
                composerMo14944y.mo14902E(bitmapPainter7);
                objMo14909L = bitmapPainter7;
            }
            m11890c((BitmapPainter) objMo14909L, str, modifier4, value, composerMo14944y, i6 & 8176, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            j4 = value;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11896b(Composer composer2, int i9) {
                    IconKt.m11889b(imageBitmap, str, modifier2, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11896b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0187  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:88:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0123  */
    /* JADX WARN: Code duplicated, block: B:91:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x012c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0134  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    /* JADX INFO: renamed from: c */
    public static final void m11890c(final Painter painter, final String str, Modifier modifier, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long value;
        Modifier modifier3;
        Modifier modifier4;
        boolean z2;
        Object objMo14909L;
        Modifier modifierM21748d;
        final Modifier modifier5;
        final long j4;
        boolean z3;
        Object objMo14909L2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i6;
        Composer composerMo14944y = composer.mo14944y(-2142239481);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(painter) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                value = j3;
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(value)) {
                    i6 = 1024;
                } else {
                    i6 = C13781a.f101803n;
                }
                i5 |= i6;
            } else {
                value = j3;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        modifier4 = modifier3;
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    modifier4 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2142239481, i5, -1, "androidx.compose.material3.Icon (Icon.kt:143)");
                }
                z2 = (((i5 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(value)) || (i5 & 3072) == 2048;
                objMo14909L = composerMo14944y.mo14909L();
                if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    if (Color.m17828n(value, Color.INSTANCE.m17842f())) {
                        objMo14909L = null;
                    } else {
                        objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, value, 0, 2, null);
                    }
                    composerMo14944y.mo14902E(objMo14909L);
                }
                ColorFilter colorFilter = (ColorFilter) objMo14909L;
                composerMo14944y.mo14936q(-2144891392);
                if (str != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11900b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11900b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L2, 1, null);
                } else {
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifier6 = modifierM21748d;
                composerMo14944y.mo14933n();
                long j5 = value;
                BoxKt.m5073a(PainterModifierKt.m17150b(m11892e(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter, 22, null).mo2732j0(modifier6), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                j4 = j5;
            } else {
                composerMo14944y.mo14930k();
                modifier5 = modifier2;
                j4 = value;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11897b(Composer composer2, int i8) {
                        IconKt.m11890c(painter, str, modifier5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11897b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            value = j3;
            if ((i4 & 8) == 0) {
                i6 = 1024;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        } else {
            value = j3;
        }
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    modifier4 = modifier3;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2142239481, i5, -1, "androidx.compose.material3.Icon (Icon.kt:143)");
            }
            if (((i5 & 7168) ^ 3072) <= 2048) {
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                if (Color.m17828n(value, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, value, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                if (Color.m17828n(value, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, value, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            }
            ColorFilter colorFilter2 = (ColorFilter) objMo14909L;
            composerMo14944y.mo14936q(-2144891392);
            if (str != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11900b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11900b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11900b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11900b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L2, 1, null);
            } else {
                modifierM21748d = Modifier.INSTANCE;
            }
            Modifier modifier7 = modifierM21748d;
            composerMo14944y.mo14933n();
            long j6 = value;
            BoxKt.m5073a(PainterModifierKt.m17150b(m11892e(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter2, 22, null).mo2732j0(modifier7), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            j4 = j6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    modifier4 = modifier3;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2142239481, i5, -1, "androidx.compose.material3.Icon (Icon.kt:143)");
            }
            if (((i5 & 7168) ^ 3072) <= 2048) {
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                if (Color.m17828n(value, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, value, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                if (Color.m17828n(value, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, value, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            }
            ColorFilter colorFilter3 = (ColorFilter) objMo14909L;
            composerMo14944y.mo14936q(-2144891392);
            if (str != null) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11900b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11900b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11900b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11900b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion3, false, (Function1) objMo14909L2, 1, null);
            } else {
                modifierM21748d = Modifier.INSTANCE;
            }
            Modifier modifier8 = modifierM21748d;
            composerMo14944y.mo14933n();
            long j7 = value;
            BoxKt.m5073a(PainterModifierKt.m17150b(m11892e(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter3, 22, null).mo2732j0(modifier8), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            j4 = j7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11897b(Composer composer2, int i8) {
                    IconKt.m11890c(painter, str, modifier5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11897b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0 A[PHI: r3 r5
      0x00a0: PHI (r3v18 int) = (r3v13 int), (r3v19 int) binds: [B:66:0x00aa, B:60:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r5v9 androidx.compose.ui.Modifier) = (r5v6 androidx.compose.ui.Modifier), (r5v11 androidx.compose.ui.Modifier) binds: [B:66:0x00aa, B:60:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m11891d(final ImageVector imageVector, final String str, Modifier modifier, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        long j4;
        Modifier modifier3;
        long value;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-126890956);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(imageVector) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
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
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        j4 = j3;
                        int i8 = composerMo14944y.mo14941v(j4) ? C13781a.f101803n : 1024;
                        i5 |= i8;
                    } else {
                        j4 = j3;
                    }
                    i5 |= i8;
                } else {
                    j4 = j3;
                }
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                        }
                        m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j4 = value;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        modifier3 = modifier2;
                    }
                    value = j4;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                    }
                    m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j4 = value;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j5 = j4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11895b(Composer composer2, int i9) {
                            IconKt.m11891d(imageVector, str, modifier4, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11895b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                    }
                    i5 |= i8;
                } else {
                    j4 = j3;
                }
                i5 |= i8;
            } else {
                j4 = j3;
            }
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                }
                m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j4 = value;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                }
                m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j4 = value;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j6 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11895b(Composer composer2, int i9) {
                        IconKt.m11891d(imageVector, str, modifier4, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11895b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                    }
                    i5 |= i8;
                } else {
                    j4 = j3;
                }
                i5 |= i8;
            } else {
                j4 = j3;
            }
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                }
                m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j4 = value;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                    } else {
                        value = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
                }
                m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j4 = value;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j7 = j4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11895b(Composer composer2, int i9) {
                        IconKt.m11891d(imageVector, str, modifier4, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11895b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                }
                i5 |= i8;
            } else {
                j4 = j3;
            }
            i5 |= i8;
        } else {
            j4 = j3;
        }
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    value = j4;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    value = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
            }
            m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j4 = value;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    value = j4;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue();
                } else {
                    value = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-126890956, i5, -1, "androidx.compose.material3.Icon (Icon.kt:70)");
            }
            m11890c(VectorPainterKt.m19039h(imageVector, composerMo14944y, i5 & 14), str, modifier3, value, composerMo14944y, VectorPainter.f27333n | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j4 = value;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j8 = j4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11895b(Composer composer2, int i9) {
                    IconKt.m11891d(imageVector, str, modifier4, j8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11895b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private static final Modifier m11892e(Modifier modifier, Painter painter) {
        return modifier.mo2732j0((Size.m17534f(painter.getIntrinsicSize(), Size.INSTANCE.m17542a()) || m11894g(painter.getIntrinsicSize())) ? f18253a : Modifier.INSTANCE);
    }

    /* JADX INFO: renamed from: f */
    private static final Modifier m11893f(Modifier modifier, Painter painter) {
        Modifier modifierM19681a;
        if (Size.m17534f(painter.getIntrinsicSize(), Size.INSTANCE.m17542a()) || m11894g(painter.getIntrinsicSize())) {
            modifierM19681a = f18253a;
        } else {
            long intrinsicSize = painter.getIntrinsicSize();
            final float fM17537i = Size.m17537i(intrinsicSize);
            final float fM17535g = Size.m17535g(intrinsicSize);
            modifierM19681a = LayoutModifierKt.m19681a(Modifier.INSTANCE, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.IconKt$defaultSizeForColorProducer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final MeasureResult m11902b(MeasureScope measureScope, Measurable measurable, long j3) {
                    final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.INSTANCE.m23527c((int) fM17537i, (int) fM17535g));
                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.IconKt$defaultSizeForColorProducer$1.1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11903b(Placeable.PlacementScope placementScope) {
                            Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11903b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m11902b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                }
            });
        }
        return modifier.mo2732j0(modifierM19681a);
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m11894g(long j3) {
        return Float.isInfinite(Size.m17537i(j3)) && Float.isInfinite(Size.m17535g(j3));
    }
}
