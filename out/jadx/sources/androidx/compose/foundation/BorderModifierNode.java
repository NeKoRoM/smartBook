package androidx.compose.foundation;

import androidx.compose.p005ui.draw.CacheDrawModifierNode;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.ImageBitmapConfig;
import androidx.compose.p005ui.graphics.ImageBitmapKt;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathOperation;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0013\u001a\u00020\u0012*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u001a\u001a\u00020\u0012*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR0\u0010'\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u000b\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00104\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m150671d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/unit/Dp;", "widthParameter", "Landroidx/compose/ui/graphics/Brush;", "brushParameter", "Landroidx/compose/ui/graphics/Shape;", "shapeParameter", "<init>", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/draw/CacheDrawScope;", "brush", "Landroidx/compose/ui/graphics/Outline$Generic;", "outline", "", "fillArea", "", "strokeWidth", "Landroidx/compose/ui/draw/DrawResult;", "z2", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Generic;ZF)Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/graphics/Outline$Rounded;", "Landroidx/compose/ui/geometry/Offset;", "topLeft", "Landroidx/compose/ui/geometry/Size;", "borderSize", "A2", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/foundation/BorderCache;", "r", "Landroidx/compose/foundation/BorderCache;", "borderCache", "value", "s", "F", "D2", "()F", "F2", "(F)V", "width", "t", "Landroidx/compose/ui/graphics/Brush;", "B2", "()Landroidx/compose/ui/graphics/Brush;", "E2", "(Landroidx/compose/ui/graphics/Brush;)V", "u", "Landroidx/compose/ui/graphics/Shape;", "C2", "()Landroidx/compose/ui/graphics/Shape;", "B0", "(Landroidx/compose/ui/graphics/Shape;)V", "shape", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "v", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "drawWithCacheModifierNode", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BorderModifierNode extends DelegatingNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private BorderCache borderCache;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Brush brush;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Shape shape;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final CacheDrawModifierNode drawWithCacheModifierNode;

    private BorderModifierNode(float f3, Brush brush, Shape shape) {
        this.width = f3;
        this.brush = brush;
        this.shape = shape;
        this.drawWithCacheModifierNode = (CacheDrawModifierNode) m20001r2(DrawModifierKt.m17137a(new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                if (cacheDrawScope.mo4383D1(this.f5642g.getWidth()) < 0.0f || Size.m17536h(cacheDrawScope.m17120b()) <= 0.0f) {
                    return BorderKt.m3912j(cacheDrawScope);
                }
                float f4 = 2;
                float fMin = Math.min(C1840Dp.m23555j(this.f5642g.getWidth(), C1840Dp.INSTANCE.m23560a()) ? 1.0f : (float) Math.ceil(cacheDrawScope.mo4383D1(this.f5642g.getWidth())), (float) Math.ceil(Size.m17536h(cacheDrawScope.m17120b()) / f4));
                float f5 = fMin / f4;
                long jM17475a = OffsetKt.m17475a(f5, f5);
                long jM17544a = SizeKt.m17544a(Size.m17537i(cacheDrawScope.m17120b()) - fMin, Size.m17535g(cacheDrawScope.m17120b()) - fMin);
                boolean z2 = f4 * fMin > Size.m17536h(cacheDrawScope.m17120b());
                Outline outlineMo3980a = this.f5642g.getShape().mo3980a(cacheDrawScope.m17120b(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
                if (outlineMo3980a instanceof Outline.Generic) {
                    BorderModifierNode borderModifierNode = this.f5642g;
                    return borderModifierNode.m3920z2(cacheDrawScope, borderModifierNode.getBrush(), (Outline.Generic) outlineMo3980a, z2, fMin);
                }
                if (outlineMo3980a instanceof Outline.Rounded) {
                    BorderModifierNode borderModifierNode2 = this.f5642g;
                    return borderModifierNode2.m3917A2(cacheDrawScope, borderModifierNode2.getBrush(), (Outline.Rounded) outlineMo3980a, jM17475a, jM17544a, z2, fMin);
                }
                if (outlineMo3980a instanceof Outline.Rectangle) {
                    return BorderKt.m3913k(cacheDrawScope, this.f5642g.getBrush(), jM17475a, jM17544a, z2, fMin);
                }
                throw new NoWhenBranchMatchedException();
            }
        }));
    }

    public /* synthetic */ BorderModifierNode(float f3, Brush brush, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, brush, shape);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public final DrawResult m3917A2(CacheDrawScope cacheDrawScope, final Brush brush, Outline.Rounded rounded, final long j3, final long j4, final boolean z2, final float f3) {
        if (RoundRectKt.m17528g(rounded.getRoundRect())) {
            final long topLeftCornerRadius = rounded.getRoundRect().getTopLeftCornerRadius();
            final float f4 = f3 / 2;
            final Stroke stroke = new Stroke(f3, 0.0f, 0, 0, null, 30, null);
            return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3929b(ContentDrawScope contentDrawScope) throws Throwable {
                    long j5;
                    contentDrawScope.mo18457J0();
                    if (z2) {
                        DrawScope.CC.m18474p(contentDrawScope, brush, 0L, 0L, topLeftCornerRadius, 0.0f, null, null, 0, 246, null);
                        return;
                    }
                    float fM17428e = CornerRadius.m17428e(topLeftCornerRadius);
                    float f5 = f4;
                    if (fM17428e >= f5) {
                        DrawScope.CC.m18474p(contentDrawScope, brush, j3, j4, BorderKt.m3914l(topLeftCornerRadius, f5), 0.0f, stroke, null, 0, 208, null);
                        return;
                    }
                    float f6 = f3;
                    float fM17537i = Size.m17537i(contentDrawScope.mo18415b()) - f3;
                    float fM17535g = Size.m17535g(contentDrawScope.mo18415b()) - f3;
                    int iM17813a = ClipOp.INSTANCE.m17813a();
                    Brush brush2 = brush;
                    long j6 = topLeftCornerRadius;
                    DrawContext drawContext = contentDrawScope.getDrawContext();
                    long jMo18439b = drawContext.mo18439b();
                    drawContext.mo18442e().mo17556e();
                    try {
                        drawContext.getTransform().mo18449a(f6, f6, fM17537i, fM17535g, iM17813a);
                        j5 = jMo18439b;
                        try {
                            DrawScope.CC.m18474p(contentDrawScope, brush2, 0L, 0L, j6, 0.0f, null, null, 0, 246, null);
                            drawContext.mo18442e().mo17567p();
                            drawContext.mo18443f(j5);
                        } catch (Throwable th) {
                            th = th;
                            drawContext.mo18442e().mo17567p();
                            drawContext.mo18443f(j5);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j5 = jMo18439b;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                    m3929b((ContentDrawScope) obj);
                    return Unit.f175455a;
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.m151741g(borderCache);
        final Path pathM3911i = BorderKt.m3911i(borderCache.m3902g(), rounded.getRoundRect(), f3, z2);
        return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3930b(ContentDrawScope contentDrawScope) {
                contentDrawScope.mo18457J0();
                DrawScope.CC.m18469k(contentDrawScope, pathM3911i, brush, 0.0f, null, null, 0, 60, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3930b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00db  */
    /* JADX INFO: renamed from: z2 */
    public final DrawResult m3920z2(CacheDrawScope cacheDrawScope, final Brush brush, final Outline.Generic generic, boolean z2, float f3) throws Throwable {
        int iM17954b;
        ColorFilter colorFilterM17845b;
        boolean z3;
        Canvas canvas;
        ImageBitmap imageBitmap;
        float f4;
        long j3;
        DrawContext drawContext;
        if (z2) {
            return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3927b(ContentDrawScope contentDrawScope) {
                    contentDrawScope.mo18457J0();
                    DrawScope.CC.m18469k(contentDrawScope, generic.getPath(), brush, 0.0f, null, null, 0, 60, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3927b((ContentDrawScope) obj);
                    return Unit.f175455a;
                }
            });
        }
        if (brush instanceof SolidColor) {
            iM17954b = ImageBitmapConfig.INSTANCE.m17953a();
            colorFilterM17845b = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((SolidColor) brush).getValue(), 0, 2, null);
        } else {
            iM17954b = ImageBitmapConfig.INSTANCE.m17954b();
            colorFilterM17845b = null;
        }
        final Rect bounds = generic.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.m151741g(borderCache);
        Path pathM3902g = borderCache.m3902g();
        pathM3902g.reset();
        AbstractC1568q2.m18761c(pathM3902g, bounds, null, 2, null);
        pathM3902g.mo17670o(pathM3902g, generic.getPath(), PathOperation.INSTANCE.m18062a());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final long jM23642a = IntSizeKt.m23642a((int) Math.ceil(bounds.m17503v()), (int) Math.ceil(bounds.m17495n()));
        BorderCache borderCache2 = this.borderCache;
        Intrinsics.m151741g(borderCache2);
        ImageBitmap imageBitmap2 = borderCache2.imageBitmap;
        Canvas canvas2 = borderCache2.canvas;
        ImageBitmapConfig imageBitmapConfigM17946f = imageBitmap2 != null ? ImageBitmapConfig.m17946f(imageBitmap2.mo17600b()) : null;
        if (!(imageBitmapConfigM17946f == null ? false : ImageBitmapConfig.m17949i(imageBitmapConfigM17946f.getValue(), ImageBitmapConfig.INSTANCE.m17954b()))) {
            z3 = ImageBitmapConfig.m17948h(iM17954b, imageBitmap2 != null ? ImageBitmapConfig.m17946f(imageBitmap2.mo17600b()) : null);
        }
        if (imageBitmap2 == null || canvas2 == null || Size.m17537i(cacheDrawScope.m17120b()) > imageBitmap2.getWidth() || Size.m17535g(cacheDrawScope.m17120b()) > imageBitmap2.getHeight() || !z3) {
            ImageBitmap imageBitmapM17959b = ImageBitmapKt.m17959b(IntSize.m23637g(jM23642a), IntSize.m23636f(jM23642a), iM17954b, false, null, 24, null);
            borderCache2.imageBitmap = imageBitmapM17959b;
            Canvas canvasM17802a = androidx.compose.p005ui.graphics.CanvasKt.m17802a(imageBitmapM17959b);
            borderCache2.canvas = canvasM17802a;
            canvas = canvasM17802a;
            imageBitmap = imageBitmapM17959b;
        } else {
            imageBitmap = imageBitmap2;
            canvas = canvas2;
        }
        CanvasDrawScope canvasDrawScope = borderCache2.canvasDrawScope;
        if (canvasDrawScope == null) {
            canvasDrawScope = new CanvasDrawScope();
            borderCache2.canvasDrawScope = canvasDrawScope;
        }
        CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        long jM23646e = IntSizeKt.m23646e(jM23642a);
        LayoutDirection layoutDirection = cacheDrawScope.getLayoutDirection();
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.getDrawParams();
        Density density = drawParams.getDensity();
        LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
        Canvas canvas3 = drawParams.getCanvas();
        long size = drawParams.getSize();
        CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope2.getDrawParams();
        drawParams2.m18435j(cacheDrawScope);
        drawParams2.m18436k(layoutDirection);
        drawParams2.m18434i(canvas);
        drawParams2.m18437l(jM23646e);
        canvas.mo17556e();
        long jM17837a = Color.INSTANCE.m17837a();
        BlendMode.Companion companion = BlendMode.INSTANCE;
        DrawScope.CC.m18473o(canvasDrawScope2, jM17837a, 0L, jM23646e, 0.0f, null, null, companion.m17757a(), 58, null);
        float f5 = -bounds.m17496o();
        float f6 = -bounds.m17499r();
        canvasDrawScope2.getDrawContext().getTransform().mo18450b(f5, f6);
        try {
            f6 = f6;
            f4 = f5;
            try {
                DrawScope.CC.m18469k(canvasDrawScope2, generic.getPath(), brush, 0.0f, new Stroke(f3 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f7 = 1;
                float fM17537i = (Size.m17537i(canvasDrawScope2.mo18415b()) + f7) / Size.m17537i(canvasDrawScope2.mo18415b());
                float fM17535g = (Size.m17535g(canvasDrawScope2.mo18415b()) + f7) / Size.m17535g(canvasDrawScope2.mo18415b());
                long jMo18411E0 = canvasDrawScope2.mo18411E0();
                DrawContext drawContext2 = canvasDrawScope2.getDrawContext();
                long jMo18439b = drawContext2.mo18439b();
                drawContext2.mo18442e().mo17556e();
                try {
                    drawContext2.getTransform().mo18453e(fM17537i, fM17535g, jMo18411E0);
                    drawContext = drawContext2;
                    try {
                        DrawScope.CC.m18469k(canvasDrawScope2, pathM3902g, brush, 0.0f, null, null, companion.m17757a(), 28, null);
                        drawContext.mo18442e().mo17567p();
                        drawContext.mo18443f(jMo18439b);
                        canvasDrawScope2.getDrawContext().getTransform().mo18450b(-f4, -f6);
                        canvas.mo17567p();
                        CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope2.getDrawParams();
                        drawParams3.m18435j(density);
                        drawParams3.m18436k(layoutDirection2);
                        drawParams3.m18434i(canvas3);
                        drawParams3.m18437l(size);
                        imageBitmap.mo17599a();
                        objectRef.f175969b = imageBitmap;
                        final ColorFilter colorFilter = colorFilterM17845b;
                        return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3928b(ContentDrawScope contentDrawScope) {
                                contentDrawScope.mo18457J0();
                                float fM17496o = bounds.m17496o();
                                float fM17499r = bounds.m17499r();
                                Ref.ObjectRef objectRef2 = objectRef;
                                long j4 = jM23642a;
                                ColorFilter colorFilter2 = colorFilter;
                                contentDrawScope.getDrawContext().getTransform().mo18450b(fM17496o, fM17499r);
                                try {
                                    DrawScope.CC.m18465g(contentDrawScope, (ImageBitmap) objectRef2.f175969b, 0L, j4, 0L, 0L, 0.0f, null, colorFilter2, 0, 0, 890, null);
                                } finally {
                                    contentDrawScope.getDrawContext().getTransform().mo18450b(-fM17496o, -fM17499r);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3928b((ContentDrawScope) obj);
                                return Unit.f175455a;
                            }
                        });
                    } catch (Throwable th) {
                        th = th;
                        j3 = jMo18439b;
                        try {
                            drawContext.mo18442e().mo17567p();
                            drawContext.mo18443f(j3);
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            canvasDrawScope2.getDrawContext().getTransform().mo18450b(-f4, -f6);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j3 = jMo18439b;
                    drawContext = drawContext2;
                }
            } catch (Throwable th4) {
                th = th4;
                f6 = f6;
                f4 = f4;
            }
        } catch (Throwable th5) {
            th = th5;
            f4 = f5;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m3921B0(Shape shape) {
        if (Intrinsics.m151739e(this.shape, shape)) {
            return;
        }
        this.shape = shape;
        this.drawWithCacheModifierNode.mo17114m1();
    }

    /* JADX INFO: renamed from: B2, reason: from getter */
    public final Brush getBrush() {
        return this.brush;
    }

    /* JADX INFO: renamed from: C2, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: E2 */
    public final void m3925E2(Brush brush) {
        if (Intrinsics.m151739e(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        this.drawWithCacheModifierNode.mo17114m1();
    }

    /* JADX INFO: renamed from: F2 */
    public final void m3926F2(float f3) {
        if (C1840Dp.m23555j(this.width, f3)) {
            return;
        }
        this.width = f3;
        this.drawWithCacheModifierNode.mo17114m1();
    }
}
