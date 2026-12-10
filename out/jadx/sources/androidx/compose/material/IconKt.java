package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.PainterModifierKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a8\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0016\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "imageVector", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "tint", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "a", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/painter/Painter;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/geometry/Size;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Z", "Landroidx/compose/ui/Modifier;", "DefaultIconSizeModifier", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconKt {

    /* JADX INFO: renamed from: a */
    private static final Modifier f13318a = SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(24));

    /* JADX WARN: Code duplicated, block: B:102:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ac  */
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
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0148  */
    /* JADX WARN: Code duplicated, block: B:96:0x0150  */
    /* JADX WARN: Code duplicated, block: B:99:0x0163  */
    /* JADX INFO: renamed from: a */
    public static final void m9719a(final Painter painter, final String str, Modifier modifier, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM17826l;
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
        Composer composerMo14944y = composer.mo14944y(-1142959010);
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
                jM17826l = j3;
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(jM17826l)) {
                    i6 = 1024;
                } else {
                    i6 = C13781a.f101803n;
                }
                i5 |= i6;
            } else {
                jM17826l = j3;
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
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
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
                    ComposerKt.m15078S(-1142959010, i5, -1, "androidx.compose.material.Icon (Icon.kt:134)");
                }
                z2 = (((i5 & 7168) ^ 3072) <= 2048 && composerMo14944y.mo14941v(jM17826l)) || (i5 & 3072) == 2048;
                objMo14909L = composerMo14944y.mo14909L();
                if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    if (Color.m17828n(jM17826l, Color.INSTANCE.m17842f())) {
                        objMo14909L = null;
                    } else {
                        objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17826l, 0, 2, null);
                    }
                    composerMo14944y.mo14902E(objMo14909L);
                }
                ColorFilter colorFilter = (ColorFilter) objMo14909L;
                if (str != null) {
                    composerMo14944y.mo14936q(980462681);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9724b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9724b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L2, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(980601995);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                long j5 = jM17826l;
                BoxKt.m5073a(PainterModifierKt.m17150b(m9721c(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter, 22, null).mo2732j0(modifierM21748d), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                j4 = j5;
            } else {
                composerMo14944y.mo14930k();
                modifier5 = modifier2;
                j4 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconKt$Icon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9723b(Composer composer2, int i8) {
                        IconKt.m9719a(painter, str, modifier5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9723b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            jM17826l = j3;
            if ((i4 & 8) == 0) {
                i6 = 1024;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        } else {
            jM17826l = j3;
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
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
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
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1142959010, i5, -1, "androidx.compose.material.Icon (Icon.kt:134)");
            }
            if (((i5 & 7168) ^ 3072) <= 2048) {
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                if (Color.m17828n(jM17826l, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17826l, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                if (Color.m17828n(jM17826l, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17826l, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            }
            ColorFilter colorFilter2 = (ColorFilter) objMo14909L;
            if (str != null) {
                composerMo14944y.mo14936q(980462681);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9724b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9724b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9724b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9724b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L2, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(980601995);
                composerMo14944y.mo14933n();
                modifierM21748d = Modifier.INSTANCE;
            }
            long j6 = jM17826l;
            BoxKt.m5073a(PainterModifierKt.m17150b(m9721c(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter2, 22, null).mo2732j0(modifierM21748d), composerMo14944y, 0);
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
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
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
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1142959010, i5, -1, "androidx.compose.material.Icon (Icon.kt:134)");
            }
            if (((i5 & 7168) ^ 3072) <= 2048) {
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                if (Color.m17828n(jM17826l, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17826l, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                if (Color.m17828n(jM17826l, Color.INSTANCE.m17842f())) {
                    objMo14909L = null;
                } else {
                    objMo14909L = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, jM17826l, 0, 2, null);
                }
                composerMo14944y.mo14902E(objMo14909L);
            }
            ColorFilter colorFilter3 = (ColorFilter) objMo14909L;
            if (str != null) {
                composerMo14944y.mo14936q(980462681);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9724b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9724b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9724b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9724b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion3, false, (Function1) objMo14909L2, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(980601995);
                composerMo14944y.mo14933n();
                modifierM21748d = Modifier.INSTANCE;
            }
            long j7 = jM17826l;
            BoxKt.m5073a(PainterModifierKt.m17150b(m9721c(GraphicsLayerModifierKt.m17912d(modifier4), painter), painter, false, null, ContentScale.INSTANCE.m19622d(), 0.0f, colorFilter3, 22, null).mo2732j0(modifierM21748d), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            j4 = j7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconKt$Icon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9723b(Composer composer2, int i8) {
                    IconKt.m9719a(painter, str, modifier5, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9723b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9720b(ImageVector imageVector, String str, Modifier modifier, long j3, Composer composer, int i3, int i4) {
        Modifier modifier2 = (i4 & 4) != 0 ? Modifier.INSTANCE : modifier;
        long jM17826l = (i4 & 8) != 0 ? Color.m17826l(((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composer.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-800853103, i3, -1, "androidx.compose.material.Icon (Icon.kt:66)");
        }
        m9719a(VectorPainterKt.m19039h(imageVector, composer, i3 & 14), str, modifier2, jM17826l, composer, VectorPainter.f27333n | (i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3 & 896) | (i3 & 7168), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    /* JADX INFO: renamed from: c */
    private static final Modifier m9721c(Modifier modifier, Painter painter) {
        return modifier.mo2732j0((Size.m17534f(painter.getIntrinsicSize(), Size.INSTANCE.m17542a()) || m9722d(painter.getIntrinsicSize())) ? f13318a : Modifier.INSTANCE);
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m9722d(long j3) {
        return Float.isInfinite(Size.m17537i(j3)) && Float.isInfinite(Size.m17535g(j3));
    }
}
