package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\" \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\b\u001a\u00020\t*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "g", "(Landroidx/compose/foundation/shape/CornerBasedShape;)Landroidx/compose/foundation/shape/CornerBasedShape;", "a", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/Shapes;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "value", "Landroidx/compose/ui/graphics/Shape;", "c", "(Landroidx/compose/material3/Shapes;Landroidx/compose/material3/tokens/ShapeKeyTokens;)Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalShapes", "e", "(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ShapesKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f20168a = CompositionLocalKt.m15174g(new Function0<Shapes>() { // from class: androidx.compose.material3.ShapesKt$LocalShapes$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Shapes invoke() {
            return new Shapes(null, null, null, null, null, 31, null);
        }
    });

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20170a;

        static {
            int[] iArr = new int[ShapeKeyTokens.values().length];
            try {
                iArr[ShapeKeyTokens.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraLargeTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraSmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraSmallTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ShapeKeyTokens.CornerFull.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLarge.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLargeEnd.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLargeTop.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ShapeKeyTokens.CornerMedium.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ShapeKeyTokens.CornerNone.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ShapeKeyTokens.CornerSmall.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f20170a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final CornerBasedShape m12683a(CornerBasedShape cornerBasedShape) {
        float f3 = (float) 0.0d;
        return CornerBasedShape.m6864d(cornerBasedShape, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), null, null, 12, null);
    }

    /* JADX INFO: renamed from: b */
    public static final CornerBasedShape m12684b(CornerBasedShape cornerBasedShape) {
        float f3 = (float) 0.0d;
        return CornerBasedShape.m6864d(cornerBasedShape, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), null, null, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public static final Shape m12685c(Shapes shapes, ShapeKeyTokens shapeKeyTokens) {
        switch (WhenMappings.f20170a[shapeKeyTokens.ordinal()]) {
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return m12689g(shapes.getExtraLarge());
            case 3:
                return shapes.getExtraSmall();
            case 4:
                return m12689g(shapes.getExtraSmall());
            case 5:
                return RoundedCornerShapeKt.m6881f();
            case 6:
                return shapes.getLarge();
            case 7:
                return m12684b(shapes.getLarge());
            case 8:
                return m12689g(shapes.getLarge());
            case 9:
                return shapes.getMedium();
            case 10:
                return RectangleShapeKt.m18089a();
            case 11:
                return shapes.getSmall();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final ProvidableCompositionLocal m12686d() {
        return f20168a;
    }

    /* JADX INFO: renamed from: e */
    public static final Shape m12687e(ShapeKeyTokens shapeKeyTokens, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1629172543, i3, -1, "androidx.compose.material3.<get-value> (Shapes.kt:191)");
        }
        Shape shapeM12685c = m12685c(MaterialTheme.f18408a.m12008b(composer, 6), shapeKeyTokens);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12685c;
    }

    /* JADX INFO: renamed from: f */
    public static final CornerBasedShape m12688f(CornerBasedShape cornerBasedShape) {
        float f3 = (float) 0.0d;
        return CornerBasedShape.m6864d(cornerBasedShape, null, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), null, 9, null);
    }

    /* JADX INFO: renamed from: g */
    public static final CornerBasedShape m12689g(CornerBasedShape cornerBasedShape) {
        float f3 = (float) 0.0d;
        return CornerBasedShape.m6864d(cornerBasedShape, null, null, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), 3, null);
    }
}
