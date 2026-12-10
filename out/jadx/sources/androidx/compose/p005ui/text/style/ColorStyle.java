package androidx.compose.p005ui.text.style;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/text/style/ColorStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", "value", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getValue-0d7_KjU", "()J", "color", "Landroidx/compose/ui/graphics/Brush;", "e", "()Landroidx/compose/ui/graphics/Brush;", "brush", "", "a", "()F", "alpha", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final /* data */ class ColorStyle implements TextForegroundStyle {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long value;

    private ColorStyle(long j3) {
        this.value = j3;
        if (j3 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    public /* synthetic */ ColorStyle(long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3);
    }

    @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: a */
    public float mo23303a() {
        return Color.m17829o(getValue());
    }

    @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getValue() {
        return this.value;
    }

    @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: c */
    public /* synthetic */ TextForegroundStyle mo23305c(Function0 function0) {
        return TextForegroundStyle.CC.m23461b(this, function0);
    }

    @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: d */
    public /* synthetic */ TextForegroundStyle mo23306d(TextForegroundStyle textForegroundStyle) {
        return TextForegroundStyle.CC.m23460a(this, textForegroundStyle);
    }

    @Override // androidx.compose.p005ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: e */
    public Brush mo23307e() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ColorStyle) && Color.m17828n(this.value, ((ColorStyle) other).value);
    }

    public int hashCode() {
        return Color.m17834t(this.value);
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) Color.m17835u(this.value)) + ')';
    }
}
