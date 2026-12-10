package androidx.compose.p005ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\n\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u0017*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\"\u0010\u001d\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u001cH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\r\u001a\u0017\u0010\u001e\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u001e\u0010\u0014\u001a\u001f\u0010\u001f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001f\u0010\u0016\u001a\u0017\u0010!\u001a\u00020 *\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b!\u0010\"\u001a\"\u0010#\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020 H\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010\r\u001a\u0017\u0010%\u001a\u00020$*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b%\u0010\"\u001a\"\u0010&\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020$H\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010\r\u001a\u0017\u0010'\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b'\u0010\u0014\u001a\u001f\u0010(\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b(\u0010\u0016\u001a\u0017\u0010*\u001a\u00020)*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b*\u0010\"\u001a\"\u0010+\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020)H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010\r\u001a'\u0010.\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u000e\u0010\u000f\u001a\n\u0018\u00010,j\u0004\u0018\u0001`-H\u0000¢\u0006\u0004\b.\u0010/\u001a!\u00101\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b1\u00102*\n\u00103\"\u00020\u00032\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m150671d2 = {"Landroidx/compose/ui/graphics/Paint;", "a", "()Landroidx/compose/ui/graphics/Paint;", "Landroid/graphics/Paint;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Paint;)Landroidx/compose/ui/graphics/Paint;", "j", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "Landroidx/compose/ui/graphics/BlendMode;", C14170v8.a.f104004s, "", "l", "(Landroid/graphics/Paint;I)V", "Landroidx/compose/ui/graphics/ColorFilter;", "value", C13832nb.f102296q, "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/ColorFilter;)V", "", "c", "(Landroid/graphics/Paint;)F", CampaignEx.JSON_KEY_AD_K, "(Landroid/graphics/Paint;F)V", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Paint;)J", "m", "(Landroid/graphics/Paint;J)V", "Landroidx/compose/ui/graphics/PaintingStyle;", "v", "i", "u", "Landroidx/compose/ui/graphics/StrokeCap;", "f", "(Landroid/graphics/Paint;)I", "r", "Landroidx/compose/ui/graphics/StrokeJoin;", "g", "s", "h", "t", "Landroidx/compose/ui/graphics/FilterQuality;", "e", "o", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", CampaignEx.JSON_KEY_AD_Q, "(Landroid/graphics/Paint;Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/PathEffect;", TtmlNode.TAG_P, "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/PathEffect;)V", "NativePaint", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidPaint_androidKt {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26416a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f26417b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f26418c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26416a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f26417b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f26418c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Paint m17633a() {
        return new AndroidPaint();
    }

    /* JADX INFO: renamed from: b */
    public static final Paint m17634b(Paint paint) {
        return new AndroidPaint(paint);
    }

    /* JADX INFO: renamed from: c */
    public static final float m17635c(Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    /* JADX INFO: renamed from: d */
    public static final long m17636d(Paint paint) {
        return ColorKt.m17848b(paint.getColor());
    }

    /* JADX INFO: renamed from: e */
    public static final int m17637e(Paint paint) {
        return !paint.isFilterBitmap() ? FilterQuality.INSTANCE.m17895b() : FilterQuality.INSTANCE.m17894a();
    }

    /* JADX INFO: renamed from: f */
    public static final int m17638f(Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i3 = strokeCap == null ? -1 : WhenMappings.f26417b[strokeCap.ordinal()];
        if (i3 == 1) {
            return StrokeCap.INSTANCE.m18176a();
        }
        if (i3 != 2) {
            return i3 != 3 ? StrokeCap.INSTANCE.m18176a() : StrokeCap.INSTANCE.m18178c();
        }
        return StrokeCap.INSTANCE.m18177b();
    }

    /* JADX INFO: renamed from: g */
    public static final int m17639g(Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i3 = strokeJoin == null ? -1 : WhenMappings.f26418c[strokeJoin.ordinal()];
        if (i3 == 1) {
            return StrokeJoin.INSTANCE.m18190b();
        }
        if (i3 != 2) {
            return i3 != 3 ? StrokeJoin.INSTANCE.m18190b() : StrokeJoin.INSTANCE.m18191c();
        }
        return StrokeJoin.INSTANCE.m18189a();
    }

    /* JADX INFO: renamed from: h */
    public static final float m17640h(Paint paint) {
        return paint.getStrokeMiter();
    }

    /* JADX INFO: renamed from: i */
    public static final float m17641i(Paint paint) {
        return paint.getStrokeWidth();
    }

    /* JADX INFO: renamed from: j */
    public static final Paint m17642j() {
        return new Paint(7);
    }

    /* JADX INFO: renamed from: k */
    public static final void m17643k(Paint paint, float f3) {
        paint.setAlpha((int) Math.rint(f3 * 255.0f));
    }

    /* JADX INFO: renamed from: l */
    public static final void m17644l(Paint paint, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            WrapperVerificationHelperMethods.f26745a.m18227a(paint, i3);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AndroidBlendMode_androidKt.m17549c(i3)));
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m17645m(Paint paint, long j3) {
        paint.setColor(ColorKt.m17856j(j3));
    }

    /* JADX INFO: renamed from: n */
    public static final void m17646n(Paint paint, ColorFilter colorFilter) {
        paint.setColorFilter(colorFilter != null ? AndroidColorFilter_androidKt.m17583c(colorFilter) : null);
    }

    /* JADX INFO: renamed from: o */
    public static final void m17647o(Paint paint, int i3) {
        paint.setFilterBitmap(!FilterQuality.m17890e(i3, FilterQuality.INSTANCE.m17895b()));
    }

    /* JADX INFO: renamed from: p */
    public static final void m17648p(Paint paint, PathEffect pathEffect) {
        AndroidPathEffect androidPathEffect = (AndroidPathEffect) pathEffect;
        paint.setPathEffect(androidPathEffect != null ? androidPathEffect.getNativePathEffect() : null);
    }

    /* JADX INFO: renamed from: q */
    public static final void m17649q(Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    /* JADX INFO: renamed from: r */
    public static final void m17650r(Paint paint, int i3) {
        Paint.Cap cap;
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        if (StrokeCap.m18172g(i3, companion.m18178c())) {
            cap = Paint.Cap.SQUARE;
        } else if (StrokeCap.m18172g(i3, companion.m18177b())) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = StrokeCap.m18172g(i3, companion.m18176a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: s */
    public static final void m17651s(Paint paint, int i3) {
        Paint.Join join;
        StrokeJoin.Companion companion = StrokeJoin.INSTANCE;
        if (StrokeJoin.m18185g(i3, companion.m18190b())) {
            join = Paint.Join.MITER;
        } else if (StrokeJoin.m18185g(i3, companion.m18189a())) {
            join = Paint.Join.BEVEL;
        } else {
            join = StrokeJoin.m18185g(i3, companion.m18191c()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    /* JADX INFO: renamed from: t */
    public static final void m17652t(Paint paint, float f3) {
        paint.setStrokeMiter(f3);
    }

    /* JADX INFO: renamed from: u */
    public static final void m17653u(Paint paint, float f3) {
        paint.setStrokeWidth(f3);
    }

    /* JADX INFO: renamed from: v */
    public static final void m17654v(Paint paint, int i3) {
        paint.setStyle(PaintingStyle.m18032e(i3, PaintingStyle.INSTANCE.m18037b()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
