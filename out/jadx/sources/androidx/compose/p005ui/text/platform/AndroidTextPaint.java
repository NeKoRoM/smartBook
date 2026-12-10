package androidx.compose.p005ui.text.platform;

import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.PaintingStyle;
import androidx.compose.p005ui.graphics.ShaderBrush;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.text.platform.extensions.TextPaintExtensions_androidKt;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextDrawStyleKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010#R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010\u0010\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010\n\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0012R*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001c\u00101\u0012\u0004\b6\u0010\n\u001a\u0004\b2\u00103\"\u0004\b4\u00105R2\u0010?\u001a\u0012\u0012\f\u0012\n\u0018\u000108j\u0004\u0018\u0001`9\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R0\u0010F\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0081\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0004\b \u0010@\u0012\u0004\bE\u0010\n\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010GR\u0014\u0010I\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010HR*\u0010M\u001a\u00020'2\u0006\u0010J\u001a\u00020'8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b%\u0010K\"\u0004\b+\u0010L\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m150671d2 = {"Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroid/text/TextPaint;", "", "flags", "", "density", "<init>", "(IF)V", "", "a", "()V", "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "i", "(Landroidx/compose/ui/text/style/TextDecoration;)V", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "h", "(Landroidx/compose/ui/graphics/Shadow;)V", "Landroidx/compose/ui/graphics/Color;", "color", "f", "(J)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "Landroidx/compose/ui/geometry/Size;", "size", "alpha", "e", "(Landroidx/compose/ui/graphics/Brush;JF)V", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "g", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)V", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "backingComposePaint", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/style/TextDecoration;", "Landroidx/compose/ui/graphics/BlendMode;", "c", "I", "backingBlendMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/Shadow;", "getShadow$ui_text_release", "()Landroidx/compose/ui/graphics/Shadow;", "setShadow$ui_text_release", "getShadow$ui_text_release$annotations", "Landroidx/compose/ui/graphics/Brush;", "getBrush$ui_text_release", "()Landroidx/compose/ui/graphics/Brush;", "setBrush$ui_text_release", "(Landroidx/compose/ui/graphics/Brush;)V", "getBrush$ui_text_release$annotations", "Landroidx/compose/runtime/State;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "Landroidx/compose/runtime/State;", "getShaderState$ui_text_release", "()Landroidx/compose/runtime/State;", "setShaderState$ui_text_release", "(Landroidx/compose/runtime/State;)V", "shaderState", "Landroidx/compose/ui/geometry/Size;", "getBrushSize-VsRJwc0$ui_text_release", "()Landroidx/compose/ui/geometry/Size;", "setBrushSize-iaC8Vc4$ui_text_release", "(Landroidx/compose/ui/geometry/Size;)V", "getBrushSize-VsRJwc0$ui_text_release$annotations", "brushSize", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "()Landroidx/compose/ui/graphics/Paint;", "composePaint", "value", "()I", "(I)V", "blendMode", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidTextPaint extends TextPaint {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Paint backingComposePaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private TextDecoration textDecoration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int backingBlendMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Shadow shadow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Brush brush;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private State shaderState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Size brushSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private DrawStyle drawStyle;

    public AndroidTextPaint(int i3, float f3) {
        super(i3);
        ((TextPaint) this).density = f3;
        this.textDecoration = TextDecoration.INSTANCE.m23435c();
        this.backingBlendMode = DrawScope.INSTANCE.m18477a();
        this.shadow = Shadow.INSTANCE.m18119a();
    }

    /* JADX INFO: renamed from: a */
    private final void m23222a() {
        this.shaderState = null;
        this.brush = null;
        this.brushSize = null;
        setShader(null);
    }

    /* JADX INFO: renamed from: c */
    private final Paint m23223c() {
        Paint paint = this.backingComposePaint;
        if (paint != null) {
            return paint;
        }
        Paint paintM17634b = AndroidPaint_androidKt.m17634b(this);
        this.backingComposePaint = paintM17634b;
        return paintM17634b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBackingBlendMode() {
        return this.backingBlendMode;
    }

    /* JADX INFO: renamed from: d */
    public final void m23225d(int i3) {
        if (BlendMode.m17724F(i3, this.backingBlendMode)) {
            return;
        }
        m23223c().mo17613E(i3);
        this.backingBlendMode = i3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX INFO: renamed from: e */
    public final void m23226e(final Brush brush, final long size, float alpha) {
        if (brush == null) {
            m23222a();
            return;
        }
        if (brush instanceof SolidColor) {
            m23227f(TextDrawStyleKt.m23458c(((SolidColor) brush).getValue(), alpha));
            return;
        }
        if (brush instanceof ShaderBrush) {
            if (Intrinsics.m151739e(this.brush, brush)) {
                Size size2 = this.brushSize;
                if (!(size2 == null ? false : Size.m17534f(size2.getPackedValue(), size))) {
                    if (size != 9205357640488583168L) {
                        this.brush = brush;
                        this.brushSize = Size.m17531c(size);
                        this.shaderState = SnapshotStateKt.m15822e(new Function0<Shader>() { // from class: androidx.compose.ui.text.platform.AndroidTextPaint$setBrush$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Shader invoke() {
                                return ((ShaderBrush) brush).mo17800c(size);
                            }
                        });
                    }
                }
            } else {
                if (size != 9205357640488583168L) {
                    this.brush = brush;
                    this.brushSize = Size.m17531c(size);
                    this.shaderState = SnapshotStateKt.m15822e(new Function0<Shader>() { // from class: androidx.compose.ui.text.platform.AndroidTextPaint$setBrush$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Shader invoke() {
                            return ((ShaderBrush) brush).mo17800c(size);
                        }
                    });
                }
            }
            Paint paintM23223c = m23223c();
            State state = this.shaderState;
            paintM23223c.mo17616H(state != null ? (Shader) state.getValue() : null);
            AndroidTextPaint_androidKt.m23232a(this, alpha);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23227f(long color) {
        if (color != 16) {
            setColor(ColorKt.m17856j(color));
            m23222a();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m23228g(DrawStyle drawStyle) {
        if (drawStyle == null || Intrinsics.m151739e(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (Intrinsics.m151739e(drawStyle, Fill.f26874a)) {
            setStyle(android.graphics.Paint.Style.FILL);
            return;
        }
        if (drawStyle instanceof Stroke) {
            m23223c().mo17610B(PaintingStyle.INSTANCE.m18037b());
            Stroke stroke = (Stroke) drawStyle;
            m23223c().mo17611C(stroke.getWidth());
            m23223c().mo17609A(stroke.getMiter());
            m23223c().mo17627u(stroke.getJoin());
            m23223c().mo17624r(stroke.getCap());
            m23223c().mo17614F(stroke.getPathEffect());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m23229h(Shadow shadow) {
        if (shadow == null || Intrinsics.m151739e(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (Intrinsics.m151739e(shadow, Shadow.INSTANCE.m18119a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(TextPaintExtensions_androidKt.m23279b(this.shadow.getBlurRadius()), Offset.m17462m(this.shadow.getOffset()), Offset.m17463n(this.shadow.getOffset()), ColorKt.m17856j(this.shadow.getColor()));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m23230i(TextDecoration textDecoration) {
        if (textDecoration == null || Intrinsics.m151739e(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        TextDecoration.Companion companion = TextDecoration.INSTANCE;
        setUnderlineText(textDecoration.m23431d(companion.m23436d()));
        setStrikeThruText(this.textDecoration.m23431d(companion.m23434b()));
    }
}
