package androidx.compose.p005ui.graphics.vector.compat;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.BrushKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.PathParser;
import androidx.compose.p005ui.graphics.vector.VectorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a$\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0016\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\b*\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a9\u0010$\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a9\u0010%\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m150671d2 = {"", "id", "Landroidx/compose/ui/graphics/StrokeCap;", "defValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)I", "Landroidx/compose/ui/graphics/StrokeJoin;", "c", "Lorg/xmlpull/v1/XmlPullParser;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/xmlpull/v1/XmlPullParser;)Z", "Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;", "Landroid/content/res/Resources;", "res", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "builder", "nestedGroups", "g", "(Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Landroidx/compose/ui/graphics/vector/ImageVector$Builder;I)I", "j", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", "a", "(Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "", "i", "(Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Landroidx/compose/ui/graphics/vector/ImageVector$Builder;)V", "Landroidx/core/content/res/ComplexColorCompat;", "complexColor", "Landroidx/compose/ui/graphics/Brush;", "e", "(Landroidx/core/content/res/ComplexColorCompat;)Landroidx/compose/ui/graphics/Brush;", "f", "h", "I", "FILL_TYPE_WINDING", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class XmlVectorParser_androidKt {

    /* JADX INFO: renamed from: a */
    private static final int f27421a = 0;

    /* JADX INFO: renamed from: a */
    public static final ImageVector.Builder m19105a(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) throws XmlPullParserException {
        long jM17842f;
        int iM17782z;
        ColorStateList colorStateListM19063e;
        AndroidVectorResources androidVectorResources = AndroidVectorResources.f27395a;
        TypedArray typedArrayM19069k = androidVectorParser.m19069k(resources, theme, attributeSet, androidVectorResources.m19075F());
        boolean zM19062d = androidVectorParser.m19062d(typedArrayM19069k, "autoMirrored", androidVectorResources.m19079a(), false);
        float fM19065g = androidVectorParser.m19065g(typedArrayM19069k, "viewportWidth", androidVectorResources.m19077H(), 0.0f);
        float fM19065g2 = androidVectorParser.m19065g(typedArrayM19069k, "viewportHeight", androidVectorResources.m19076G(), 0.0f);
        if (fM19065g <= 0.0f) {
            throw new XmlPullParserException(typedArrayM19069k.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fM19065g2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM19069k.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float fM19059a = androidVectorParser.m19059a(typedArrayM19069k, androidVectorResources.m19078I(), 0.0f);
        float fM19059a2 = androidVectorParser.m19059a(typedArrayM19069k, androidVectorResources.m19092n(), 0.0f);
        if (typedArrayM19069k.hasValue(androidVectorResources.m19073D())) {
            TypedValue typedValue = new TypedValue();
            typedArrayM19069k.getValue(androidVectorResources.m19073D(), typedValue);
            jM17842f = (typedValue.type == 2 || (colorStateListM19063e = androidVectorParser.m19063e(typedArrayM19069k, theme, "tint", androidVectorResources.m19073D())) == null) ? Color.INSTANCE.m17842f() : ColorKt.m17848b(colorStateListM19063e.getDefaultColor());
        } else {
            jM17842f = Color.INSTANCE.m17842f();
        }
        long j3 = jM17842f;
        int iM19061c = androidVectorParser.m19061c(typedArrayM19069k, androidVectorResources.m19074E(), -1);
        if (iM19061c == -1) {
            iM17782z = BlendMode.INSTANCE.m17782z();
        } else if (iM19061c == 3) {
            iM17782z = BlendMode.INSTANCE.m17755B();
        } else if (iM19061c == 5) {
            iM17782z = BlendMode.INSTANCE.m17782z();
        } else if (iM19061c != 9) {
            switch (iM19061c) {
                case 14:
                    iM17782z = BlendMode.INSTANCE.m17773q();
                    break;
                case 15:
                    iM17782z = BlendMode.INSTANCE.m17778v();
                    break;
                case 16:
                    iM17782z = BlendMode.INSTANCE.m17776t();
                    break;
                default:
                    iM17782z = BlendMode.INSTANCE.m17782z();
                    break;
            }
        } else {
            iM17782z = BlendMode.INSTANCE.m17781y();
        }
        int i3 = iM17782z;
        float fM23553h = C1840Dp.m23553h(fM19059a / resources.getDisplayMetrics().density);
        float fM23553h2 = C1840Dp.m23553h(fM19059a2 / resources.getDisplayMetrics().density);
        typedArrayM19069k.recycle();
        return new ImageVector.Builder(null, fM23553h, fM23553h2, fM19065g, fM19065g2, j3, i3, zM19062d, 1, null);
    }

    /* JADX INFO: renamed from: b */
    private static final int m19106b(int i3, int i4) {
        if (i3 == 0) {
            return StrokeCap.INSTANCE.m18176a();
        }
        if (i3 != 1) {
            return i3 != 2 ? i4 : StrokeCap.INSTANCE.m18178c();
        }
        return StrokeCap.INSTANCE.m18177b();
    }

    /* JADX INFO: renamed from: c */
    private static final int m19107c(int i3, int i4) {
        if (i3 == 0) {
            return StrokeJoin.INSTANCE.m18190b();
        }
        if (i3 != 1) {
            return i3 != 2 ? i4 : StrokeJoin.INSTANCE.m18189a();
        }
        return StrokeJoin.INSTANCE.m18191c();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19108d(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() != 1) {
            return xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static final Brush m19109e(ComplexColorCompat complexColorCompat) {
        if (!complexColorCompat.m26980l()) {
            return null;
        }
        Shader shaderM26975f = complexColorCompat.m26975f();
        return shaderM26975f != null ? BrushKt.m17799a(shaderM26975f) : new SolidColor(ColorKt.m17848b(complexColorCompat.m26974e()), null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m19110f(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ImageVector.Builder builder) {
        AndroidVectorResources androidVectorResources = AndroidVectorResources.f27395a;
        TypedArray typedArrayM19069k = androidVectorParser.m19069k(resources, theme, attributeSet, androidVectorResources.m19080b());
        String strM19067i = androidVectorParser.m19067i(typedArrayM19069k, androidVectorResources.m19081c());
        if (strM19067i == null) {
            strM19067i = "";
        }
        String str = strM19067i;
        String strM19067i2 = androidVectorParser.m19067i(typedArrayM19069k, androidVectorResources.m19082d());
        List listM19017e = strM19067i2 == null ? VectorKt.m19017e() : PathParser.m18944c(androidVectorParser.pathParser, strM19067i2, null, 2, null);
        typedArrayM19069k.recycle();
        builder.m18831a((254 & 1) != 0 ? "" : str, (254 & 2) != 0 ? 0.0f : 0.0f, (254 & 4) != 0 ? 0.0f : 0.0f, (254 & 8) != 0 ? 0.0f : 0.0f, (254 & 16) != 0 ? 1.0f : 0.0f, (254 & 32) == 0 ? 0.0f : 1.0f, (254 & 64) != 0 ? 0.0f : 0.0f, (254 & 128) == 0 ? 0.0f : 0.0f, (254 & 256) != 0 ? VectorKt.m19017e() : listM19017e);
    }

    /* JADX INFO: renamed from: g */
    public static final int m19111g(AndroidVectorParser androidVectorParser, Resources resources, AttributeSet attributeSet, Resources.Theme theme, ImageVector.Builder builder, int i3) throws XmlPullParserException {
        int eventType = androidVectorParser.getXmlParser().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !Intrinsics.m151739e("group", androidVectorParser.getXmlParser().getName())) {
                return i3;
            }
            int i4 = i3 + 1;
            for (int i5 = 0; i5 < i4; i5++) {
                builder.m18834g();
            }
            return 0;
        }
        String name = androidVectorParser.getXmlParser().getName();
        if (name == null) {
            return i3;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i3;
            }
            m19110f(androidVectorParser, resources, theme, attributeSet, builder);
            return i3 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i3;
            }
            m19113i(androidVectorParser, resources, theme, attributeSet, builder);
            return i3;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i3;
        }
        m19112h(androidVectorParser, resources, theme, attributeSet, builder);
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static final void m19112h(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ImageVector.Builder builder) {
        AndroidVectorResources androidVectorResources = AndroidVectorResources.f27395a;
        TypedArray typedArrayM19069k = androidVectorParser.m19069k(resources, theme, attributeSet, androidVectorResources.m19083e());
        float fM19065g = androidVectorParser.m19065g(typedArrayM19069k, "rotation", androidVectorResources.m19087i(), 0.0f);
        float fM19060b = androidVectorParser.m19060b(typedArrayM19069k, androidVectorResources.m19085g(), 0.0f);
        float fM19060b2 = androidVectorParser.m19060b(typedArrayM19069k, androidVectorResources.m19086h(), 0.0f);
        float fM19065g2 = androidVectorParser.m19065g(typedArrayM19069k, "scaleX", androidVectorResources.m19088j(), 1.0f);
        float fM19065g3 = androidVectorParser.m19065g(typedArrayM19069k, "scaleY", androidVectorResources.m19089k(), 1.0f);
        float fM19065g4 = androidVectorParser.m19065g(typedArrayM19069k, "translateX", androidVectorResources.m19090l(), 0.0f);
        float fM19065g5 = androidVectorParser.m19065g(typedArrayM19069k, "translateY", androidVectorResources.m19091m(), 0.0f);
        String strM19067i = androidVectorParser.m19067i(typedArrayM19069k, androidVectorResources.m19084f());
        if (strM19067i == null) {
            strM19067i = "";
        }
        typedArrayM19069k.recycle();
        builder.m18831a(strM19067i, fM19065g, fM19060b, fM19060b2, fM19065g2, fM19065g3, fM19065g4, fM19065g5, VectorKt.m19017e());
    }

    /* JADX INFO: renamed from: i */
    public static final void m19113i(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ImageVector.Builder builder) {
        AndroidVectorResources androidVectorResources = AndroidVectorResources.f27395a;
        TypedArray typedArrayM19069k = androidVectorParser.m19069k(resources, theme, attributeSet, androidVectorResources.m19093o());
        if (!TypedArrayUtils.m27048j(androidVectorParser.getXmlParser(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strM19067i = androidVectorParser.m19067i(typedArrayM19069k, androidVectorResources.m19096r());
        if (strM19067i == null) {
            strM19067i = "";
        }
        String str = strM19067i;
        String strM19067i2 = androidVectorParser.m19067i(typedArrayM19069k, androidVectorResources.m19097s());
        List listM19017e = strM19067i2 == null ? VectorKt.m19017e() : PathParser.m18944c(androidVectorParser.pathParser, strM19067i2, null, 2, null);
        ComplexColorCompat complexColorCompatM19064f = androidVectorParser.m19064f(typedArrayM19069k, theme, "fillColor", androidVectorResources.m19095q(), 0);
        float fM19065g = androidVectorParser.m19065g(typedArrayM19069k, "fillAlpha", androidVectorResources.m19094p(), 1.0f);
        int iM19106b = m19106b(androidVectorParser.m19066h(typedArrayM19069k, "strokeLineCap", androidVectorResources.m19100v(), -1), StrokeCap.INSTANCE.m18176a());
        int iM19107c = m19107c(androidVectorParser.m19066h(typedArrayM19069k, "strokeLineJoin", androidVectorResources.m19101w(), -1), StrokeJoin.INSTANCE.m18189a());
        float fM19065g2 = androidVectorParser.m19065g(typedArrayM19069k, "strokeMiterLimit", androidVectorResources.m19102x(), 1.0f);
        ComplexColorCompat complexColorCompatM19064f2 = androidVectorParser.m19064f(typedArrayM19069k, theme, "strokeColor", androidVectorResources.m19099u(), 0);
        float fM19065g3 = androidVectorParser.m19065g(typedArrayM19069k, "strokeAlpha", androidVectorResources.m19098t(), 1.0f);
        float fM19065g4 = androidVectorParser.m19065g(typedArrayM19069k, "strokeWidth", androidVectorResources.m19103y(), 1.0f);
        float fM19065g5 = androidVectorParser.m19065g(typedArrayM19069k, "trimPathEnd", androidVectorResources.m19104z(), 1.0f);
        float fM19065g6 = androidVectorParser.m19065g(typedArrayM19069k, "trimPathOffset", androidVectorResources.m19071B(), 0.0f);
        float fM19065g7 = androidVectorParser.m19065g(typedArrayM19069k, "trimPathStart", androidVectorResources.m19072C(), 0.0f);
        int iM19066h = androidVectorParser.m19066h(typedArrayM19069k, "fillType", androidVectorResources.m19070A(), f27421a);
        typedArrayM19069k.recycle();
        Brush brushM19109e = m19109e(complexColorCompatM19064f);
        Brush brushM19109e2 = m19109e(complexColorCompatM19064f2);
        PathFillType.Companion companion = PathFillType.INSTANCE;
        builder.m18832c(listM19017e, iM19066h == 0 ? companion.m18050b() : companion.m18049a(), str, brushM19109e, fM19065g, brushM19109e2, fM19065g3, fM19065g4, iM19106b, iM19107c, fM19065g2, fM19065g7, fM19065g5, fM19065g6);
    }

    /* JADX INFO: renamed from: j */
    public static final XmlPullParser m19114j(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
