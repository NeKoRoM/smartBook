package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.C13588if;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a&\u0010\n\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a*\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a$\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aD\u0010\u001f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020#*\u00020#2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u001a-\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020'2\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020-0,H\u0007¢\u0006\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "image", "Landroidx/compose/ui/graphics/vector/VectorPainter;", "h", "(Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Dp;", "defaultWidth", "defaultHeight", "Landroidx/compose/ui/geometry/Size;", "f", "(Landroidx/compose/ui/unit/Density;FF)J", "defaultSize", "", "viewportWidth", "viewportHeight", "g", "(JFF)J", "Landroidx/compose/ui/graphics/Color;", "tintColor", "Landroidx/compose/ui/graphics/BlendMode;", "tintBlendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "c", "(JI)Landroidx/compose/ui/graphics/ColorFilter;", "viewportSize", "", "name", "intrinsicColorFilter", "", "autoMirror", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/vector/VectorPainter;JJLjava/lang/String;Landroidx/compose/ui/graphics/ColorFilter;Z)Landroidx/compose/ui/graphics/vector/VectorPainter;", "density", "imageVector", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "root", "e", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/vector/GroupComponent;)Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "currentGroup", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/vector/GroupComponent;Landroidx/compose/ui/graphics/vector/VectorGroup;)Landroidx/compose/ui/graphics/vector/GroupComponent;", "group", "", "Landroidx/compose/ui/graphics/vector/VectorConfig;", C13588if.f100694p, "", "a", "(Landroidx/compose/ui/graphics/vector/VectorGroup;Ljava/util/Map;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorPainterKt {
    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0173  */
    /* JADX WARN: Code duplicated, block: B:48:0x017c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:53:0x025d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0271  */
    /* JADX WARN: Code duplicated, block: B:59:0x027a  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m19032a(final VectorGroup vectorGroup, Map map, Composer composer, final int i3, final int i4) {
        int i5;
        Map map2;
        Map mapK;
        Iterator<VectorNode> it;
        final Map map3;
        Composer composer2;
        final VectorNode next;
        Map map4;
        Composer composer3;
        final Map map5;
        VectorConfig vectorConfig;
        VectorConfig vectorConfig2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-446179233);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(vectorGroup) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 == 0) {
            if ((i3 & 48) == 0) {
                map2 = map;
                i5 |= composerMo14944y.mo14911N(map2) ? 32 : 16;
            }
            if ((i5 & 19) == 18 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    mapK = MapsKt.m151206k();
                } else {
                    mapK = map2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-446179233, i5, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
                }
                it = vectorGroup.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next instanceof VectorPath) {
                        composerMo14944y.mo14936q(-23647808);
                        VectorPath vectorPath = (VectorPath) next;
                        vectorConfig2 = (VectorConfig) mapK.get(vectorPath.getName());
                        if (vectorConfig2 == null) {
                            vectorConfig2 = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1
                                @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                                /* JADX INFO: renamed from: a */
                                public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                    return AbstractC1590a.m19057a(this, vectorProperty, obj);
                                }
                            };
                        }
                        VectorConfig vectorConfig3 = vectorConfig2;
                        Composer composer4 = composerMo14944y;
                        VectorComposeKt.m18971b((List) vectorConfig3.mo18999a(VectorProperty.PathData.f27366a, vectorPath.getPathData()), vectorPath.getPathFillType(), vectorPath.getName(), (Brush) vectorConfig3.mo18999a(VectorProperty.Fill.f27364a, vectorPath.getFill()), ((Number) vectorConfig3.mo18999a(VectorProperty.FillAlpha.f27365a, Float.valueOf(vectorPath.getFillAlpha()))).floatValue(), (Brush) vectorConfig3.mo18999a(VectorProperty.Stroke.f27372a, vectorPath.getStroke()), ((Number) vectorConfig3.mo18999a(VectorProperty.StrokeAlpha.f27373a, Float.valueOf(vectorPath.getStrokeAlpha()))).floatValue(), ((Number) vectorConfig3.mo18999a(VectorProperty.StrokeLineWidth.f27374a, Float.valueOf(vectorPath.getStrokeLineWidth()))).floatValue(), vectorPath.getStrokeLineCap(), vectorPath.getStrokeLineJoin(), vectorPath.getStrokeLineMiter(), ((Number) vectorConfig3.mo18999a(VectorProperty.TrimPathStart.f27379a, Float.valueOf(vectorPath.getTrimPathStart()))).floatValue(), ((Number) vectorConfig3.mo18999a(VectorProperty.TrimPathEnd.f27377a, Float.valueOf(vectorPath.getTrimPathEnd()))).floatValue(), ((Number) vectorConfig3.mo18999a(VectorProperty.TrimPathOffset.f27378a, Float.valueOf(vectorPath.getTrimPathOffset()))).floatValue(), composer4, 0, 0, 0);
                        composer4.mo14933n();
                        it = it;
                        mapK = mapK;
                        composerMo14944y = composer4;
                    } else {
                        Iterator<VectorNode> it2 = it;
                        map4 = mapK;
                        composer3 = composerMo14944y;
                        if (next instanceof VectorGroup) {
                            composer3.mo14936q(-21815553);
                            VectorGroup vectorGroup2 = (VectorGroup) next;
                            map5 = map4;
                            vectorConfig = (VectorConfig) map5.get(vectorGroup2.getName());
                            if (vectorConfig == null) {
                                vectorConfig = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2
                                    @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                                    /* JADX INFO: renamed from: a */
                                    public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                        return AbstractC1590a.m19057a(this, vectorProperty, obj);
                                    }
                                };
                            }
                            VectorComposeKt.m18970a(vectorGroup2.getName(), ((Number) vectorConfig.mo18999a(VectorProperty.Rotation.f27369a, Float.valueOf(vectorGroup2.getRotation()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotX.f27367a, Float.valueOf(vectorGroup2.getPivotX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotY.f27368a, Float.valueOf(vectorGroup2.getPivotY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleX.f27370a, Float.valueOf(vectorGroup2.getScaleX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleY.f27371a, Float.valueOf(vectorGroup2.getScaleY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateX.f27375a, Float.valueOf(vectorGroup2.getTranslationX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateY.f27376a, Float.valueOf(vectorGroup2.getTranslationY()))).floatValue(), (List) vectorConfig.mo18999a(VectorProperty.PathData.f27366a, vectorGroup2.getClipPathData()), ComposableLambdaKt.m16516e(1450046638, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m19040b(Composer composer5, int i7) {
                                    if ((i7 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1450046638, i7, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup.<anonymous> (VectorPainter.kt:514)");
                                    }
                                    VectorPainterKt.m19032a((VectorGroup) next, map5, composer5, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m19040b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, DriveFile.MODE_READ_WRITE, 0);
                            composer3.mo14933n();
                        } else {
                            map5 = map4;
                            composer3.mo14936q(-20402883);
                            composer3.mo14933n();
                        }
                        composerMo14944y = composer3;
                        mapK = map5;
                        it = it2;
                    }
                }
                map3 = mapK;
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                map3 = map2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19041b(Composer composer5, int i7) {
                        VectorPainterKt.m19032a(vectorGroup, map3, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m19041b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        map2 = map;
        if ((i5 & 19) == 18) {
            if (i6 != 0) {
                mapK = MapsKt.m151206k();
            } else {
                mapK = map2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-446179233, i5, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
            }
            it = vectorGroup.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next instanceof VectorPath) {
                    composerMo14944y.mo14936q(-23647808);
                    VectorPath vectorPath2 = (VectorPath) next;
                    vectorConfig2 = (VectorConfig) mapK.get(vectorPath2.getName());
                    if (vectorConfig2 == null) {
                        vectorConfig2 = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1
                            @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                            /* JADX INFO: renamed from: a */
                            public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                return AbstractC1590a.m19057a(this, vectorProperty, obj);
                            }
                        };
                    }
                    VectorConfig vectorConfig4 = vectorConfig2;
                    Composer composer5 = composerMo14944y;
                    VectorComposeKt.m18971b((List) vectorConfig4.mo18999a(VectorProperty.PathData.f27366a, vectorPath2.getPathData()), vectorPath2.getPathFillType(), vectorPath2.getName(), (Brush) vectorConfig4.mo18999a(VectorProperty.Fill.f27364a, vectorPath2.getFill()), ((Number) vectorConfig4.mo18999a(VectorProperty.FillAlpha.f27365a, Float.valueOf(vectorPath2.getFillAlpha()))).floatValue(), (Brush) vectorConfig4.mo18999a(VectorProperty.Stroke.f27372a, vectorPath2.getStroke()), ((Number) vectorConfig4.mo18999a(VectorProperty.StrokeAlpha.f27373a, Float.valueOf(vectorPath2.getStrokeAlpha()))).floatValue(), ((Number) vectorConfig4.mo18999a(VectorProperty.StrokeLineWidth.f27374a, Float.valueOf(vectorPath2.getStrokeLineWidth()))).floatValue(), vectorPath2.getStrokeLineCap(), vectorPath2.getStrokeLineJoin(), vectorPath2.getStrokeLineMiter(), ((Number) vectorConfig4.mo18999a(VectorProperty.TrimPathStart.f27379a, Float.valueOf(vectorPath2.getTrimPathStart()))).floatValue(), ((Number) vectorConfig4.mo18999a(VectorProperty.TrimPathEnd.f27377a, Float.valueOf(vectorPath2.getTrimPathEnd()))).floatValue(), ((Number) vectorConfig4.mo18999a(VectorProperty.TrimPathOffset.f27378a, Float.valueOf(vectorPath2.getTrimPathOffset()))).floatValue(), composer5, 0, 0, 0);
                    composer5.mo14933n();
                    it = it;
                    mapK = mapK;
                    composerMo14944y = composer5;
                } else {
                    Iterator<VectorNode> it3 = it;
                    map4 = mapK;
                    composer3 = composerMo14944y;
                    if (next instanceof VectorGroup) {
                        composer3.mo14936q(-21815553);
                        VectorGroup vectorGroup3 = (VectorGroup) next;
                        map5 = map4;
                        vectorConfig = (VectorConfig) map5.get(vectorGroup3.getName());
                        if (vectorConfig == null) {
                            vectorConfig = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2
                                @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                                /* JADX INFO: renamed from: a */
                                public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                    return AbstractC1590a.m19057a(this, vectorProperty, obj);
                                }
                            };
                        }
                        VectorComposeKt.m18970a(vectorGroup3.getName(), ((Number) vectorConfig.mo18999a(VectorProperty.Rotation.f27369a, Float.valueOf(vectorGroup3.getRotation()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotX.f27367a, Float.valueOf(vectorGroup3.getPivotX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotY.f27368a, Float.valueOf(vectorGroup3.getPivotY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleX.f27370a, Float.valueOf(vectorGroup3.getScaleX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleY.f27371a, Float.valueOf(vectorGroup3.getScaleY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateX.f27375a, Float.valueOf(vectorGroup3.getTranslationX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateY.f27376a, Float.valueOf(vectorGroup3.getTranslationY()))).floatValue(), (List) vectorConfig.mo18999a(VectorProperty.PathData.f27366a, vectorGroup3.getClipPathData()), ComposableLambdaKt.m16516e(1450046638, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m19040b(Composer composer6, int i7) {
                                if ((i7 & 3) == 2 && composer6.mo14921b()) {
                                    composer6.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1450046638, i7, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup.<anonymous> (VectorPainter.kt:514)");
                                }
                                VectorPainterKt.m19032a((VectorGroup) next, map5, composer6, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m19040b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, DriveFile.MODE_READ_WRITE, 0);
                        composer3.mo14933n();
                    } else {
                        map5 = map4;
                        composer3.mo14936q(-20402883);
                        composer3.mo14933n();
                    }
                    composerMo14944y = composer3;
                    mapK = map5;
                    it = it3;
                }
            }
            map3 = mapK;
            composer2 = composerMo14944y;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i6 != 0) {
                mapK = MapsKt.m151206k();
            } else {
                mapK = map2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-446179233, i5, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
            }
            it = vectorGroup.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next instanceof VectorPath) {
                    composerMo14944y.mo14936q(-23647808);
                    VectorPath vectorPath3 = (VectorPath) next;
                    vectorConfig2 = (VectorConfig) mapK.get(vectorPath3.getName());
                    if (vectorConfig2 == null) {
                        vectorConfig2 = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1
                            @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                            /* JADX INFO: renamed from: a */
                            public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                return AbstractC1590a.m19057a(this, vectorProperty, obj);
                            }
                        };
                    }
                    VectorConfig vectorConfig5 = vectorConfig2;
                    Composer composer6 = composerMo14944y;
                    VectorComposeKt.m18971b((List) vectorConfig5.mo18999a(VectorProperty.PathData.f27366a, vectorPath3.getPathData()), vectorPath3.getPathFillType(), vectorPath3.getName(), (Brush) vectorConfig5.mo18999a(VectorProperty.Fill.f27364a, vectorPath3.getFill()), ((Number) vectorConfig5.mo18999a(VectorProperty.FillAlpha.f27365a, Float.valueOf(vectorPath3.getFillAlpha()))).floatValue(), (Brush) vectorConfig5.mo18999a(VectorProperty.Stroke.f27372a, vectorPath3.getStroke()), ((Number) vectorConfig5.mo18999a(VectorProperty.StrokeAlpha.f27373a, Float.valueOf(vectorPath3.getStrokeAlpha()))).floatValue(), ((Number) vectorConfig5.mo18999a(VectorProperty.StrokeLineWidth.f27374a, Float.valueOf(vectorPath3.getStrokeLineWidth()))).floatValue(), vectorPath3.getStrokeLineCap(), vectorPath3.getStrokeLineJoin(), vectorPath3.getStrokeLineMiter(), ((Number) vectorConfig5.mo18999a(VectorProperty.TrimPathStart.f27379a, Float.valueOf(vectorPath3.getTrimPathStart()))).floatValue(), ((Number) vectorConfig5.mo18999a(VectorProperty.TrimPathEnd.f27377a, Float.valueOf(vectorPath3.getTrimPathEnd()))).floatValue(), ((Number) vectorConfig5.mo18999a(VectorProperty.TrimPathOffset.f27378a, Float.valueOf(vectorPath3.getTrimPathOffset()))).floatValue(), composer6, 0, 0, 0);
                    composer6.mo14933n();
                    it = it;
                    mapK = mapK;
                    composerMo14944y = composer6;
                } else {
                    Iterator<VectorNode> it4 = it;
                    map4 = mapK;
                    composer3 = composerMo14944y;
                    if (next instanceof VectorGroup) {
                        composer3.mo14936q(-21815553);
                        VectorGroup vectorGroup4 = (VectorGroup) next;
                        map5 = map4;
                        vectorConfig = (VectorConfig) map5.get(vectorGroup4.getName());
                        if (vectorConfig == null) {
                            vectorConfig = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2
                                @Override // androidx.compose.p005ui.graphics.vector.VectorConfig
                                /* JADX INFO: renamed from: a */
                                public /* synthetic */ Object mo18999a(VectorProperty vectorProperty, Object obj) {
                                    return AbstractC1590a.m19057a(this, vectorProperty, obj);
                                }
                            };
                        }
                        VectorComposeKt.m18970a(vectorGroup4.getName(), ((Number) vectorConfig.mo18999a(VectorProperty.Rotation.f27369a, Float.valueOf(vectorGroup4.getRotation()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotX.f27367a, Float.valueOf(vectorGroup4.getPivotX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.PivotY.f27368a, Float.valueOf(vectorGroup4.getPivotY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleX.f27370a, Float.valueOf(vectorGroup4.getScaleX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.ScaleY.f27371a, Float.valueOf(vectorGroup4.getScaleY()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateX.f27375a, Float.valueOf(vectorGroup4.getTranslationX()))).floatValue(), ((Number) vectorConfig.mo18999a(VectorProperty.TranslateY.f27376a, Float.valueOf(vectorGroup4.getTranslationY()))).floatValue(), (List) vectorConfig.mo18999a(VectorProperty.PathData.f27366a, vectorGroup4.getClipPathData()), ComposableLambdaKt.m16516e(1450046638, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m19040b(Composer composer7, int i7) {
                                if ((i7 & 3) == 2 && composer7.mo14921b()) {
                                    composer7.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1450046638, i7, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup.<anonymous> (VectorPainter.kt:514)");
                                }
                                VectorPainterKt.m19032a((VectorGroup) next, map5, composer7, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m19040b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, DriveFile.MODE_READ_WRITE, 0);
                        composer3.mo14933n();
                    } else {
                        map5 = map4;
                        composer3.mo14936q(-20402883);
                        composer3.mo14933n();
                    }
                    composerMo14944y = composer3;
                    mapK = map5;
                    it = it4;
                }
            }
            map3 = mapK;
            composer2 = composerMo14944y;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m19041b(Composer composer7, int i7) {
                    VectorPainterKt.m19032a(vectorGroup, map3, composer7, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m19041b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final VectorPainter m19033b(VectorPainter vectorPainter, long j3, long j4, String str, ColorFilter colorFilter, boolean z2) {
        vectorPainter.m19030v(j3);
        vectorPainter.m19027r(z2);
        vectorPainter.m19028s(colorFilter);
        vectorPainter.m19031w(j4);
        vectorPainter.m19029u(str);
        return vectorPainter;
    }

    /* JADX INFO: renamed from: c */
    private static final ColorFilter m19034c(long j3, int i3) {
        if (j3 != 16) {
            return ColorFilter.INSTANCE.m17846a(j3, i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final GroupComponent m19035d(GroupComponent groupComponent, VectorGroup vectorGroup) {
        int iM19009m = vectorGroup.m19009m();
        for (int i3 = 0; i3 < iM19009m; i3++) {
            VectorNode vectorNodeM19001b = vectorGroup.m19001b(i3);
            if (vectorNodeM19001b instanceof VectorPath) {
                PathComponent pathComponent = new PathComponent();
                VectorPath vectorPath = (VectorPath) vectorNodeM19001b;
                pathComponent.m18869k(vectorPath.getPathData());
                pathComponent.m18870l(vectorPath.getPathFillType());
                pathComponent.m18868j(vectorPath.getName());
                pathComponent.m18866h(vectorPath.getFill());
                pathComponent.m18867i(vectorPath.getFillAlpha());
                pathComponent.m18871m(vectorPath.getStroke());
                pathComponent.m18872n(vectorPath.getStrokeAlpha());
                pathComponent.m18876r(vectorPath.getStrokeLineWidth());
                pathComponent.m18873o(vectorPath.getStrokeLineCap());
                pathComponent.m18874p(vectorPath.getStrokeLineJoin());
                pathComponent.m18875q(vectorPath.getStrokeLineMiter());
                pathComponent.m18879u(vectorPath.getTrimPathStart());
                pathComponent.m18877s(vectorPath.getTrimPathEnd());
                pathComponent.m18878t(vectorPath.getTrimPathOffset());
                groupComponent.m18800i(i3, pathComponent);
            } else if (vectorNodeM19001b instanceof VectorGroup) {
                GroupComponent groupComponent2 = new GroupComponent();
                VectorGroup vectorGroup2 = (VectorGroup) vectorNodeM19001b;
                groupComponent2.m18805r(vectorGroup2.getName());
                groupComponent2.m18808u(vectorGroup2.getRotation());
                groupComponent2.m18809v(vectorGroup2.getScaleX());
                groupComponent2.m18810w(vectorGroup2.getScaleY());
                groupComponent2.m18811x(vectorGroup2.getTranslationX());
                groupComponent2.m18812y(vectorGroup2.getTranslationY());
                groupComponent2.m18806s(vectorGroup2.getPivotX());
                groupComponent2.m18807t(vectorGroup2.getPivotY());
                groupComponent2.m18804q(vectorGroup2.getClipPathData());
                m19035d(groupComponent2, vectorGroup2);
                groupComponent.m18800i(i3, groupComponent2);
            }
        }
        return groupComponent;
    }

    /* JADX INFO: renamed from: e */
    public static final VectorPainter m19036e(Density density, ImageVector imageVector, GroupComponent groupComponent) {
        long jM19037f = m19037f(density, imageVector.getDefaultWidth(), imageVector.getDefaultHeight());
        return m19033b(new VectorPainter(groupComponent), jM19037f, m19038g(jM19037f, imageVector.getViewportWidth(), imageVector.getViewportHeight()), imageVector.getName(), m19034c(imageVector.getTintColor(), imageVector.getTintBlendMode()), imageVector.getAutoMirror());
    }

    /* JADX INFO: renamed from: f */
    private static final long m19037f(Density density, float f3, float f4) {
        return SizeKt.m17544a(density.mo4383D1(f3), density.mo4383D1(f4));
    }

    /* JADX INFO: renamed from: g */
    private static final long m19038g(long j3, float f3, float f4) {
        if (Float.isNaN(f3)) {
            f3 = Size.m17537i(j3);
        }
        if (Float.isNaN(f4)) {
            f4 = Size.m17535g(j3);
        }
        return SizeKt.m17544a(f3, f4);
    }

    /* JADX INFO: renamed from: h */
    public static final VectorPainter m19039h(ImageVector imageVector, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1413834416, i3, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:171)");
        }
        Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        float genId = imageVector.getGenId();
        boolean zMo14941v = composer.mo14941v((((long) Float.floatToRawIntBits(density.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(genId) << 32));
        Object objMo14909L = composer.mo14909L();
        if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
            GroupComponent groupComponent = new GroupComponent();
            m19035d(groupComponent, imageVector.getRoot());
            Unit unit = Unit.f175455a;
            objMo14909L = m19036e(density, imageVector, groupComponent);
            composer.mo14902E(objMo14909L);
        }
        VectorPainter vectorPainter = (VectorPainter) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return vectorPainter;
    }
}
