package androidx.compose.p005ui.text.style;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ShaderBrush;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b`\u0018\u0000 \u00112\u00020\u0001:\u0002\u0014\u0015J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\b8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle;", "", "other", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/style/TextForegroundStyle;)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Lkotlin/Function0;", "c", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "color", "Landroidx/compose/ui/graphics/Brush;", "e", "()Landroidx/compose/ui/graphics/Brush;", "brush", "", "a", "()F", "alpha", "Companion", "Unspecified", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface TextForegroundStyle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f30590a;

    /* JADX INFO: renamed from: androidx.compose.ui.text.style.TextForegroundStyle$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        /* JADX INFO: renamed from: a */
        public static TextForegroundStyle m23460a(final TextForegroundStyle textForegroundStyle, TextForegroundStyle textForegroundStyle2) {
            boolean z2 = textForegroundStyle2 instanceof BrushStyle;
            if (z2 && (textForegroundStyle instanceof BrushStyle)) {
                return new BrushStyle(((BrushStyle) textForegroundStyle2).getValue(), TextDrawStyleKt.m23459d(textForegroundStyle2.getAlpha(), new Function0<Float>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(textForegroundStyle.getAlpha());
                    }
                }));
            }
            if (!z2 || (textForegroundStyle instanceof BrushStyle)) {
                return (z2 || !(textForegroundStyle instanceof BrushStyle)) ? textForegroundStyle2.mo23305c(new Function0<TextForegroundStyle>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final TextForegroundStyle invoke() {
                        return textForegroundStyle;
                    }
                }) : textForegroundStyle;
            }
            return textForegroundStyle2;
        }

        /* JADX INFO: renamed from: b */
        public static TextForegroundStyle m23461b(TextForegroundStyle textForegroundStyle, Function0 function0) {
            return !Intrinsics.m151739e(textForegroundStyle, Unspecified.f30591b) ? textForegroundStyle : (TextForegroundStyle) function0.invoke();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/text/style/TextForegroundStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Brush;", "brush", "", "alpha", "a", "(Landroidx/compose/ui/graphics/Brush;F)Landroidx/compose/ui/text/style/TextForegroundStyle;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f30590a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final TextForegroundStyle m23462a(Brush brush, float alpha) {
            if (brush == null) {
                return Unspecified.f30591b;
            }
            if (brush instanceof SolidColor) {
                return m23463b(TextDrawStyleKt.m23458c(((SolidColor) brush).getValue(), alpha));
            }
            if (brush instanceof ShaderBrush) {
                return new BrushStyle((ShaderBrush) brush, alpha);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: b */
        public final TextForegroundStyle m23463b(long color) {
            return color != 16 ? new ColorStyle(color, null) : Unspecified.f30591b;
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Unspecified;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "color", "Landroidx/compose/ui/graphics/Brush;", "e", "()Landroidx/compose/ui/graphics/Brush;", "brush", "", "a", "()F", "alpha", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Unspecified implements TextForegroundStyle {

        /* JADX INFO: renamed from: b */
        public static final Unspecified f30591b = new Unspecified();

        private Unspecified() {
        }

        @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: a */
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: b */
        public long getValue() {
            return Color.INSTANCE.m17842f();
        }

        @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: c */
        public /* synthetic */ TextForegroundStyle mo23305c(Function0 function0) {
            return CC.m23461b(this, function0);
        }

        @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: d */
        public /* synthetic */ TextForegroundStyle mo23306d(TextForegroundStyle textForegroundStyle) {
            return CC.m23460a(this, textForegroundStyle);
        }

        @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: e */
        public Brush mo23307e() {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    float getAlpha();

    /* JADX INFO: renamed from: b */
    long getValue();

    /* JADX INFO: renamed from: c */
    TextForegroundStyle mo23305c(Function0 other);

    /* JADX INFO: renamed from: d */
    TextForegroundStyle mo23306d(TextForegroundStyle other);

    /* JADX INFO: renamed from: e */
    Brush mo23307e();
}
