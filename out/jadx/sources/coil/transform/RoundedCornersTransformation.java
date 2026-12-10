package coil.transform;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import coil.decode.DecodeUtils;
import coil.p512size.Dimension;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p512size.Sizes;
import coil.p513util.Bitmaps;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001f\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcoil/transform/RoundedCornersTransformation;", "Lcoil/transform/Transformation;", "Landroid/graphics/Bitmap;", "input", "Lcoil/size/Size;", "size", "Lkotlin/Pair;", "", "c", "(Landroid/graphics/Bitmap;Lcoil/size/Size;)Lkotlin/Pair;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;Lcoil/size/Size;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "a", "F", "topLeft", "topRight", "bottomLeft", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "bottomRight", "", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RoundedCornersTransformation implements Transformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float topLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float topRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float bottomLeft;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float bottomRight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String cacheKey;

    /* JADX INFO: renamed from: c */
    private final Pair m43310c(Bitmap input, Size size) {
        if (Sizes.m43282a(size)) {
            return TuplesKt.m150704a(Integer.valueOf(input.getWidth()), Integer.valueOf(input.getHeight()));
        }
        Dimension width = size.getWidth();
        Dimension height = size.getHeight();
        if ((width instanceof Dimension.Pixels) && (height instanceof Dimension.Pixels)) {
            return TuplesKt.m150704a(Integer.valueOf(((Dimension.Pixels) width).px), Integer.valueOf(((Dimension.Pixels) height).px));
        }
        int width2 = input.getWidth();
        int height2 = input.getHeight();
        Dimension dimensionM43290d = size.m43290d();
        int i3 = dimensionM43290d instanceof Dimension.Pixels ? ((Dimension.Pixels) dimensionM43290d).px : Integer.MIN_VALUE;
        Dimension dimensionM43289c = size.m43289c();
        double dM42879c = DecodeUtils.m42879c(width2, height2, i3, dimensionM43289c instanceof Dimension.Pixels ? ((Dimension.Pixels) dimensionM43289c).px : Integer.MIN_VALUE, Scale.FILL);
        return TuplesKt.m150704a(Integer.valueOf(MathKt.m151830c(((double) input.getWidth()) * dM42879c)), Integer.valueOf(MathKt.m151830c(dM42879c * ((double) input.getHeight()))));
    }

    @Override // coil.transform.Transformation
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getCacheKey() {
        return this.cacheKey;
    }

    @Override // coil.transform.Transformation
    /* JADX INFO: renamed from: b */
    public Object mo43309b(Bitmap bitmap, Size size, Continuation continuation) {
        Paint paint = new Paint(3);
        Pair pairM43310c = m43310c(bitmap, size);
        int iIntValue = ((Number) pairM43310c.getFirst()).intValue();
        int iIntValue2 = ((Number) pairM43310c.getSecond()).intValue();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, Bitmaps.m43315c(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Matrix matrix = new Matrix();
        float fM42879c = (float) DecodeUtils.m42879c(bitmap.getWidth(), bitmap.getHeight(), iIntValue, iIntValue2, Scale.FILL);
        float f3 = 2;
        matrix.setTranslate((iIntValue - (bitmap.getWidth() * fM42879c)) / f3, (iIntValue2 - (bitmap.getHeight() * fM42879c)) / f3);
        matrix.preScale(fM42879c, fM42879c);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        float f4 = this.topLeft;
        float f5 = this.topRight;
        float f6 = this.bottomRight;
        float f7 = this.bottomLeft;
        float[] fArr = {f4, f4, f5, f5, f6, f6, f7, f7};
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) other;
            if (this.topLeft == roundedCornersTransformation.topLeft && this.topRight == roundedCornersTransformation.topRight && this.bottomLeft == roundedCornersTransformation.bottomLeft && this.bottomRight == roundedCornersTransformation.bottomRight) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.topLeft) * 31) + Float.floatToIntBits(this.topRight)) * 31) + Float.floatToIntBits(this.bottomLeft)) * 31) + Float.floatToIntBits(this.bottomRight);
    }
}
