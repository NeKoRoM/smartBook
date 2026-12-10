package androidx.compose.p005ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitType;
import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ\u0018\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u0010\"J\u0018\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209ø\u0001\u0000¢\u0006\u0004\b;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, m150671d2 = {"Landroidx/compose/ui/platform/EncodeHelper;", "", "<init>", "()V", "", CampaignEx.JSON_KEY_AD_Q, "", TtmlNode.TAG_P, "()Ljava/lang/String;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyle", "e", "(Landroidx/compose/ui/text/SpanStyle;)V", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(J)V", "Landroidx/compose/ui/unit/TextUnit;", "textUnit", "j", "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "f", "(Landroidx/compose/ui/text/font/FontWeight;)V", "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_STYLE, "o", "(I)V", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontSynthesis", "l", "Landroidx/compose/ui/text/style/BaselineShift;", "baselineShift", CampaignEx.JSON_KEY_AD_K, "(F)V", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "textGeometricTransform", "h", "(Landroidx/compose/ui/text/style/TextGeometricTransform;)V", "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "g", "(Landroidx/compose/ui/text/style/TextDecoration;)V", "Landroidx/compose/ui/graphics/Shadow;", "shadow", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/Shadow;)V", "", "byte", "a", "(B)V", "", "int", "c", "", "float", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/ULong;", "uLong", C13832nb.f102296q, "string", "i", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EncodeHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Parcel parcel = Parcel.obtain();

    /* JADX INFO: renamed from: a */
    public final void m21262a(byte b3) {
        this.parcel.writeByte(b3);
    }

    /* JADX INFO: renamed from: b */
    public final void m21263b(float f3) {
        this.parcel.writeFloat(f3);
    }

    /* JADX INFO: renamed from: c */
    public final void m21264c(int i3) {
        this.parcel.writeInt(i3);
    }

    /* JADX INFO: renamed from: d */
    public final void m21265d(Shadow shadow) {
        m21274m(shadow.getColor());
        m21263b(Offset.m17462m(shadow.getOffset()));
        m21263b(Offset.m17463n(shadow.getOffset()));
        m21263b(shadow.getBlurRadius());
    }

    /* JADX INFO: renamed from: e */
    public final void m21266e(SpanStyle spanStyle) {
        long jM22277g = spanStyle.m22277g();
        Color.Companion companion = Color.INSTANCE;
        if (!Color.m17828n(jM22277g, companion.m17842f())) {
            m21262a((byte) 1);
            m21274m(spanStyle.m22277g());
        }
        long fontSize = spanStyle.getFontSize();
        TextUnit.Companion companion2 = TextUnit.INSTANCE;
        if (!TextUnit.m23654e(fontSize, companion2.m23661a())) {
            m21262a((byte) 2);
            m21271j(spanStyle.getFontSize());
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            m21262a((byte) 3);
            m21267f(fontWeight);
        }
        FontStyle fontStyle = spanStyle.getFontStyle();
        if (fontStyle != null) {
            int value = fontStyle.getValue();
            m21262a((byte) 4);
            m21276o(value);
        }
        FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
        if (fontSynthesis != null) {
            int value2 = fontSynthesis.getValue();
            m21262a((byte) 5);
            m21273l(value2);
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            m21262a((byte) 6);
            m21270i(fontFeatureSettings);
        }
        if (!TextUnit.m23654e(spanStyle.getLetterSpacing(), companion2.m23661a())) {
            m21262a((byte) 7);
            m21271j(spanStyle.getLetterSpacing());
        }
        BaselineShift baselineShift = spanStyle.getBaselineShift();
        if (baselineShift != null) {
            float multiplier = baselineShift.getMultiplier();
            m21262a((byte) 8);
            m21272k(multiplier);
        }
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            m21262a((byte) 9);
            m21269h(textGeometricTransform);
        }
        if (!Color.m17828n(spanStyle.getBackground(), companion.m17842f())) {
            m21262a((byte) 10);
            m21274m(spanStyle.getBackground());
        }
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            m21262a(Ascii.f52493VT);
            m21268g(textDecoration);
        }
        Shadow shadow = spanStyle.getShadow();
        if (shadow != null) {
            m21262a(Ascii.f52482FF);
            m21265d(shadow);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m21267f(FontWeight fontWeight) {
        m21264c(fontWeight.m22881j());
    }

    /* JADX INFO: renamed from: g */
    public final void m21268g(TextDecoration textDecoration) {
        m21264c(textDecoration.getMask());
    }

    /* JADX INFO: renamed from: h */
    public final void m21269h(TextGeometricTransform textGeometricTransform) {
        m21263b(textGeometricTransform.getScaleX());
        m21263b(textGeometricTransform.getSkewX());
    }

    /* JADX INFO: renamed from: i */
    public final void m21270i(String string) {
        this.parcel.writeString(string);
    }

    /* JADX INFO: renamed from: j */
    public final void m21271j(long textUnit) {
        long jM23656g = TextUnit.m23656g(textUnit);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        byte b3 = 0;
        if (!TextUnitType.m23677g(jM23656g, companion.m23683c())) {
            if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
                b3 = 1;
            } else if (TextUnitType.m23677g(jM23656g, companion.m23681a())) {
                b3 = 2;
            }
        }
        m21262a(b3);
        if (TextUnitType.m23677g(TextUnit.m23656g(textUnit), companion.m23683c())) {
            return;
        }
        m21263b(TextUnit.m23657h(textUnit));
    }

    /* JADX INFO: renamed from: k */
    public final void m21272k(float baselineShift) {
        m21263b(baselineShift);
    }

    /* JADX INFO: renamed from: l */
    public final void m21273l(int fontSynthesis) {
        FontSynthesis.Companion companion = FontSynthesis.INSTANCE;
        byte b3 = 0;
        if (!FontSynthesis.m22858h(fontSynthesis, companion.m22865b())) {
            if (FontSynthesis.m22858h(fontSynthesis, companion.m22864a())) {
                b3 = 1;
            } else if (FontSynthesis.m22858h(fontSynthesis, companion.m22867d())) {
                b3 = 2;
            } else if (FontSynthesis.m22858h(fontSynthesis, companion.m22866c())) {
                b3 = 3;
            }
        }
        m21262a(b3);
    }

    /* JADX INFO: renamed from: m */
    public final void m21274m(long color) {
        m21275n(color);
    }

    /* JADX INFO: renamed from: n */
    public final void m21275n(long uLong) {
        this.parcel.writeLong(uLong);
    }

    /* JADX INFO: renamed from: o */
    public final void m21276o(int fontStyle) {
        FontStyle.Companion companion = FontStyle.INSTANCE;
        byte b3 = 0;
        if (!FontStyle.m22845f(fontStyle, companion.m22850b()) && FontStyle.m22845f(fontStyle, companion.m22849a())) {
            b3 = 1;
        }
        m21262a(b3);
    }

    /* JADX INFO: renamed from: p */
    public final String m21277p() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    /* JADX INFO: renamed from: q */
    public final void m21278q() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }
}
