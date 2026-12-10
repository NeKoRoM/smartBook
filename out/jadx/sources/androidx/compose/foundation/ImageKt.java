package androidx.compose.foundation;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.draw.PainterModifierKt;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aU\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/graphics/painter/Painter;", "painter", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/Alignment;", "alignment", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "", "a", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ImageKt {
    /* JADX WARN: Code duplicated, block: B:102:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x018d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0199  */
    /* JADX WARN: Code duplicated, block: B:119:0x019d  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0110  */
    /* JADX INFO: renamed from: a */
    public static final void m4091a(final Painter painter, final String str, Modifier modifier, Alignment alignment, ContentScale contentScale, float f3, ColorFilter colorFilter, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Alignment alignment2;
        int i7;
        int i8;
        ContentScale contentScale2;
        int i9;
        int i10;
        float f4;
        int i11;
        int i12;
        ColorFilter colorFilter2;
        int i13;
        Alignment alignmentM16913e;
        ContentScale contentScaleM19622d;
        float f5;
        Modifier modifierM21748d;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final Alignment alignment3;
        final ContentScale contentScale3;
        final Modifier modifier3;
        final ColorFilter colorFilter3;
        final float f6;
        boolean z2;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1142754848);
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
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    alignment2 = alignment;
                    if (composerMo14944y.mo14935p(alignment2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        contentScale2 = contentScale;
                        if (composerMo14944y.mo14935p(contentScale2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            f4 = f3;
                            if (composerMo14944y.mo14939t(f4)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 64;
                        if (i12 != 0) {
                            i5 |= 1572864;
                            colorFilter2 = colorFilter;
                        } else {
                            colorFilter2 = colorFilter;
                            if ((i3 & 1572864) == 0) {
                                if (composerMo14944y.mo14935p(colorFilter2)) {
                                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                } else {
                                    i13 = 524288;
                                }
                                i5 |= i13;
                            }
                        }
                        if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                alignmentM16913e = Alignment.INSTANCE.m16913e();
                            } else {
                                alignmentM16913e = alignment2;
                            }
                            if (i8 != 0) {
                                contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                            } else {
                                contentScaleM19622d = contentScale2;
                            }
                            if (i10 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f4;
                            }
                            if (i12 != 0) {
                                colorFilter2 = null;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                            }
                            if (str != null) {
                                composerMo14944y.mo14936q(1040258775);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m4094b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                modifierM21748d = SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L, 1, null);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1040398089);
                                composerMo14944y.mo14933n();
                                modifierM21748d = Modifier.INSTANCE;
                            }
                            Modifier modifierM17150b = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                            ImageKt$Image$1 imageKt$Image$1 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: a */
                                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                    return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m4092b(Placeable.PlacementScope placementScope) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m4092b((Placeable.PlacementScope) obj);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: b */
                                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: c */
                                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: d */
                                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: g */
                                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                                }
                            };
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            function0M19969a = companion2.m19969a();
                            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, imageKt$Image$1, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            function2M19970b = companion2.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            alignment3 = alignmentM16913e;
                            float f7 = f5;
                            contentScale3 = contentScaleM19622d;
                            modifier3 = modifier2;
                            colorFilter3 = colorFilter2;
                            f6 = f7;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            alignment3 = alignment2;
                            contentScale3 = contentScale2;
                            colorFilter3 = colorFilter2;
                            f6 = f4;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4093b(Composer composer2, int i15) {
                                    ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m4093b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    f4 = f3;
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        colorFilter2 = colorFilter;
                    } else {
                        colorFilter2 = colorFilter;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(colorFilter2)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion3, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b2 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$2 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b2);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion4.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$2, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion4.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion4.m19972d());
                        function2M19970b = companion4.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f8 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f8;
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion5 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion5, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b3 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$3 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b3);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion6.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$3, companion6.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion6.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion6.m19972d());
                        function2M19970b = companion6.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f9 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f9;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4093b(Composer composer2, int i15) {
                                ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m4093b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                contentScale2 = contentScale;
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        colorFilter2 = colorFilter;
                    } else {
                        colorFilter2 = colorFilter;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(colorFilter2)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion7 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion7, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b4 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$4 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b4);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion8.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$4, companion8.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion8.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion8.m19972d());
                        function2M19970b = companion8.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f10 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f10;
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion9 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion9, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b5 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$5 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b5);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion10.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$5, companion10.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion10.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion10.m19972d());
                        function2M19970b = companion10.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f11 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f11;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4093b(Composer composer2, int i15) {
                                ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m4093b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion11 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion11, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b6 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$6 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b6);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion12.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$6, companion12.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion12.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion12.m19972d());
                    function2M19970b = companion12.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f12 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f12;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion13 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion13, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b7 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$7 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b7);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion14.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$7, companion14.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion14.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion14.m19972d());
                    function2M19970b = companion14.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f13 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f13;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            alignment2 = alignment;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    contentScale2 = contentScale;
                    if (composerMo14944y.mo14935p(contentScale2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        colorFilter2 = colorFilter;
                    } else {
                        colorFilter2 = colorFilter;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(colorFilter2)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion15 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion15, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b8 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$8 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b8);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion16.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$8, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion16.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion16.m19972d());
                        function2M19970b = companion16.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f14 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f14;
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion17 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion17, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b9 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$9 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b9);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion18.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$9, companion18.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion18.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion18.m19972d());
                        function2M19970b = companion18.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f15 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f15;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4093b(Composer composer2, int i15) {
                                ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m4093b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion19 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion19, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b10 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$10 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b10);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$10, companion110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion110.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion110.m19972d());
                    function2M19970b = companion110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f16 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f16;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion111 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion111, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b11 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$11 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b11);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion112.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$11, companion112.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion112.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion112.m19972d());
                    function2M19970b = companion112.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f17 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f17;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            contentScale2 = contentScale;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion113 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion113, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b12 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$12 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b12);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion114 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion114.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$12, companion114.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion114.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion114.m19972d());
                    function2M19970b = companion114.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f18 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f18;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion115 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion115, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b13 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$13 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b13);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion116.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$13, companion116.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion116.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion116.m19972d());
                    function2M19970b = companion116.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f19 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f19;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                colorFilter2 = colorFilter;
            } else {
                colorFilter2 = colorFilter;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(colorFilter2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion117 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion117, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b14 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$14 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b14);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$14, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion118.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e14, companion118.m19972d());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f110 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f110;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion119 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion119, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b15 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$15 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b15);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion1110 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1110.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$15, companion1110.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion1110.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e15, companion1110.m19972d());
                function2M19970b = companion1110.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f111 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f111;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4093b(Composer composer2, int i15) {
                        ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4093b((Composer) obj, ((Number) obj2).intValue());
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
                alignment2 = alignment;
                if (composerMo14944y.mo14935p(alignment2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    contentScale2 = contentScale;
                    if (composerMo14944y.mo14935p(contentScale2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        colorFilter2 = colorFilter;
                    } else {
                        colorFilter2 = colorFilter;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(colorFilter2)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion1111 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion1111, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b16 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$16 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b16);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion1112 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion1112.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$16, companion1112.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion1112.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion1112.m19972d());
                        function2M19970b = companion1112.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f112 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f112;
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            alignmentM16913e = Alignment.INSTANCE.m16913e();
                        } else {
                            alignmentM16913e = alignment2;
                        }
                        if (i8 != 0) {
                            contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                        } else {
                            contentScaleM19622d = contentScale2;
                        }
                        if (i10 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f4;
                        }
                        if (i12 != 0) {
                            colorFilter2 = null;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            composerMo14944y.mo14936q(1040258775);
                            Modifier.Companion companion1113 = Modifier.INSTANCE;
                            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4094b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            modifierM21748d = SemanticsModifierKt.m21748d(companion1113, false, (Function1) objMo14909L, 1, null);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1040398089);
                            composerMo14944y.mo14933n();
                            modifierM21748d = Modifier.INSTANCE;
                        }
                        Modifier modifierM17150b17 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                        ImageKt$Image$1 imageKt$Image$17 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m4092b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m4092b((Placeable.PlacementScope) obj);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b17);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        ComposeUiNode.Companion companion1114 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion1114.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, imageKt$Image$17, companion1114.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion1114.m19973e());
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion1114.m19972d());
                        function2M19970b = companion1114.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        alignment3 = alignmentM16913e;
                        float f113 = f5;
                        contentScale3 = contentScaleM19622d;
                        modifier3 = modifier2;
                        colorFilter3 = colorFilter2;
                        f6 = f113;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4093b(Composer composer2, int i15) {
                                ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m4093b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion1115 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion1115, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b18 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$18 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b18);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion1116 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion1116.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$18, companion1116.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion1116.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion1116.m19972d());
                    function2M19970b = companion1116.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f114 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f114;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion1117 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion1117, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b19 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$19 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b19);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion1118 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion1118.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$19, companion1118.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion1118.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion1118.m19972d());
                    function2M19970b = companion1118.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f115 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f115;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            contentScale2 = contentScale;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion1119 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion1119, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b110 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$110 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b110);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion11110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$110, companion11110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion11110.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion11110.m19972d());
                    function2M19970b = companion11110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f116 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f116;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion11111 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion11111, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b111 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$111 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b111);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion11112 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11112.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$111, companion11112.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion11112.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion11112.m19972d());
                    function2M19970b = companion11112.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f117 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f117;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                colorFilter2 = colorFilter;
            } else {
                colorFilter2 = colorFilter;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(colorFilter2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion11113 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion11113, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b112 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$112 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b112);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion11114 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11114.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$112, companion11114.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion11114.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e112, companion11114.m19972d());
                function2M19970b = companion11114.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f118 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f118;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion11115 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion11115, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b113 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$113 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b113);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion11116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$113, companion11116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion11116.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e113, companion11116.m19972d());
                function2M19970b = companion11116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f119 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f119;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4093b(Composer composer2, int i15) {
                        ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4093b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        alignment2 = alignment;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                contentScale2 = contentScale;
                if (composerMo14944y.mo14935p(contentScale2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    colorFilter2 = colorFilter;
                } else {
                    colorFilter2 = colorFilter;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(colorFilter2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i5 & 599187) == 599186) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion11117 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion11117, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b114 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$114 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b114);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion11118 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11118.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$114, companion11118.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion11118.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion11118.m19972d());
                    function2M19970b = companion11118.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f1110 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f1110;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        alignmentM16913e = Alignment.INSTANCE.m16913e();
                    } else {
                        alignmentM16913e = alignment2;
                    }
                    if (i8 != 0) {
                        contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                    } else {
                        contentScaleM19622d = contentScale2;
                    }
                    if (i10 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i12 != 0) {
                        colorFilter2 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        composerMo14944y.mo14936q(1040258775);
                        Modifier.Companion companion11119 = Modifier.INSTANCE;
                        if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4094b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        modifierM21748d = SemanticsModifierKt.m21748d(companion11119, false, (Function1) objMo14909L, 1, null);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1040398089);
                        composerMo14944y.mo14933n();
                        modifierM21748d = Modifier.INSTANCE;
                    }
                    Modifier modifierM17150b115 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                    ImageKt$Image$1 imageKt$Image$115 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m4092b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m4092b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b115);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    ComposeUiNode.Companion companion111110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, imageKt$Image$115, companion111110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion111110.m19973e());
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion111110.m19972d());
                    function2M19970b = companion111110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    alignment3 = alignmentM16913e;
                    float f1111 = f5;
                    contentScale3 = contentScaleM19622d;
                    modifier3 = modifier2;
                    colorFilter3 = colorFilter2;
                    f6 = f1111;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4093b(Composer composer2, int i15) {
                            ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4093b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                colorFilter2 = colorFilter;
            } else {
                colorFilter2 = colorFilter;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(colorFilter2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion111111 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion111111, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b116 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$116 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b116);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion111112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111112.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$116, companion111112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion111112.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e116, companion111112.m19972d());
                function2M19970b = companion111112.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f1112 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f1112;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion111113 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion111113, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b117 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$117 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b117);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion111114 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111114.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$117, companion111114.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion111114.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e117, companion111114.m19972d());
                function2M19970b = companion111114.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f1113 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f1113;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4093b(Composer composer2, int i15) {
                        ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4093b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        contentScale2 = contentScale;
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14939t(f4)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                colorFilter2 = colorFilter;
            } else {
                colorFilter2 = colorFilter;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(colorFilter2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i5 & 599187) == 599186) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion111115 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion111115, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b118 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$118 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b118);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion111116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$118, companion111116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion111116.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e118, companion111116.m19972d());
                function2M19970b = companion111116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f1114 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f1114;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    alignmentM16913e = Alignment.INSTANCE.m16913e();
                } else {
                    alignmentM16913e = alignment2;
                }
                if (i8 != 0) {
                    contentScaleM19622d = ContentScale.INSTANCE.m19622d();
                } else {
                    contentScaleM19622d = contentScale2;
                }
                if (i10 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i12 != 0) {
                    colorFilter2 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    composerMo14944y.mo14936q(1040258775);
                    Modifier.Companion companion111117 = Modifier.INSTANCE;
                    if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                                SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4094b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(companion111117, false, (Function1) objMo14909L, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1040398089);
                    composerMo14944y.mo14933n();
                    modifierM21748d = Modifier.INSTANCE;
                }
                Modifier modifierM17150b119 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
                ImageKt$Image$1 imageKt$Image$119 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m4092b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m4092b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b119);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                ComposeUiNode.Companion companion111118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, imageKt$Image$119, companion111118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion111118.m19973e());
                Updater.m15877e(composerM15873a, modifierM16934e119, companion111118.m19972d());
                function2M19970b = companion111118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                alignment3 = alignmentM16913e;
                float f1115 = f5;
                contentScale3 = contentScaleM19622d;
                modifier3 = modifier2;
                colorFilter3 = colorFilter2;
                f6 = f1115;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4093b(Composer composer2, int i15) {
                        ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4093b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        f4 = f3;
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
            colorFilter2 = colorFilter;
        } else {
            colorFilter2 = colorFilter;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(colorFilter2)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
        }
        if ((i5 & 599187) == 599186) {
            if (i14 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i6 != 0) {
                alignmentM16913e = Alignment.INSTANCE.m16913e();
            } else {
                alignmentM16913e = alignment2;
            }
            if (i8 != 0) {
                contentScaleM19622d = ContentScale.INSTANCE.m19622d();
            } else {
                contentScaleM19622d = contentScale2;
            }
            if (i10 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f4;
            }
            if (i12 != 0) {
                colorFilter2 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
            }
            if (str != null) {
                composerMo14944y.mo14936q(1040258775);
                Modifier.Companion companion111119 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4094b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4094b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion111119, false, (Function1) objMo14909L, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1040398089);
                composerMo14944y.mo14933n();
                modifierM21748d = Modifier.INSTANCE;
            }
            Modifier modifierM17150b1110 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
            ImageKt$Image$1 imageKt$Image$1110 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m4092b(Placeable.PlacementScope placementScope) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4092b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: c */
                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: d */
                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: g */
                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                }
            };
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b1110);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            ComposeUiNode.Companion companion1111110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111110.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, imageKt$Image$1110, companion1111110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1111110.m19973e());
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1111110.m19972d());
            function2M19970b = companion1111110.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            alignment3 = alignmentM16913e;
            float f1116 = f5;
            contentScale3 = contentScaleM19622d;
            modifier3 = modifier2;
            colorFilter3 = colorFilter2;
            f6 = f1116;
        } else {
            if (i14 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i6 != 0) {
                alignmentM16913e = Alignment.INSTANCE.m16913e();
            } else {
                alignmentM16913e = alignment2;
            }
            if (i8 != 0) {
                contentScaleM19622d = ContentScale.INSTANCE.m19622d();
            } else {
                contentScaleM19622d = contentScale2;
            }
            if (i10 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f4;
            }
            if (i12 != 0) {
                colorFilter2 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1142754848, i5, -1, "androidx.compose.foundation.Image (Image.kt:243)");
            }
            if (str != null) {
                composerMo14944y.mo14936q(1040258775);
                Modifier.Companion companion1111111 = Modifier.INSTANCE;
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4094b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4094b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21697d());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4094b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(companion1111111, false, (Function1) objMo14909L, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1040398089);
                composerMo14944y.mo14933n();
                modifierM21748d = Modifier.INSTANCE;
            }
            Modifier modifierM17150b1111 = PainterModifierKt.m17150b(ClipKt.m17132b(modifier2.mo2732j0(modifierM21748d)), painter, false, alignmentM16913e, contentScaleM19622d, f5, colorFilter2, 2, null);
            ImageKt$Image$1 imageKt$Image$1111 = new MeasurePolicy() { // from class: androidx.compose.foundation.ImageKt$Image$1
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m4092b(Placeable.PlacementScope placementScope) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m4092b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: c */
                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: d */
                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: g */
                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                }
            };
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b1111);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            ComposeUiNode.Companion companion1111112 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111112.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, imageKt$Image$1111, companion1111112.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111112.m19973e());
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111112.m19972d());
            function2M19970b = companion1111112.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            alignment3 = alignmentM16913e;
            float f1117 = f5;
            contentScale3 = contentScaleM19622d;
            modifier3 = modifier2;
            colorFilter3 = colorFilter2;
            f6 = f1117;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4093b(Composer composer2, int i15) {
                    ImageKt.m4091a(painter, str, modifier3, alignment3, contentScale3, f6, colorFilter3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4093b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
