package androidx.compose.p005ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0002j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0014\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010#\"\u0004\b\u0012\u0010$R*\u0010'\u001a\u00020&2\u0006\u0010'\u001a\u00020&8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\r\u0010(\"\u0004\b)\u0010*R*\u0010/\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\u0002002\u0006\u0010\u001a\u001a\u0002008V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u00106\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010#\"\u0004\b5\u0010$R*\u0010:\u001a\u0002072\u0006\u0010\u001a\u001a\u0002078V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b8\u0010,\"\u0004\b9\u0010.R*\u0010>\u001a\u00020;2\u0006\u0010\u001a\u001a\u00020;8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b<\u0010,\"\u0004\b=\u0010.R$\u0010A\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010#\"\u0004\b@\u0010$R*\u0010E\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020B8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bC\u0010,\"\u0004\bD\u0010.R4\u0010J\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00112\u000e\u0010\u001a\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010N\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\b\u000e\u0010M\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006O"}, m150671d2 = {"Landroidx/compose/ui/graphics/AndroidPaint;", "Landroidx/compose/ui/graphics/Paint;", "Landroid/graphics/Paint;", "internalPaint", "<init>", "(Landroid/graphics/Paint;)V", "()V", "Landroidx/compose/ui/graphics/NativePaint;", "y", "()Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/BlendMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "_blendMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "Landroid/graphics/Shader;", "internalShader", "Landroidx/compose/ui/graphics/ColorFilter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/ColorFilter;", "internalColorFilter", "Landroidx/compose/ui/graphics/PathEffect;", "value", "e", "Landroidx/compose/ui/graphics/PathEffect;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/compose/ui/graphics/PathEffect;", "F", "(Landroidx/compose/ui/graphics/PathEffect;)V", "pathEffect", "", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/Color;", "color", "()J", "v", "(J)V", CampaignEx.JSON_KEY_AD_Q, "()I", "E", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/PaintingStyle;", "getStyle-TiuSbCo", "B", TtmlNode.TAG_STYLE, "D", "C", "strokeWidth", "Landroidx/compose/ui/graphics/StrokeCap;", "t", "r", "strokeCap", "Landroidx/compose/ui/graphics/StrokeJoin;", "w", "u", "strokeJoin", "x", "A", "strokeMiterLimit", "Landroidx/compose/ui/graphics/FilterQuality;", "J", "s", "filterQuality", "z", "()Landroid/graphics/Shader;", "H", "(Landroid/graphics/Shader;)V", "shader", "o", "()Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidPaint implements Paint {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Paint internalPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int _blendMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Shader internalShader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ColorFilter internalColorFilter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private PathEffect pathEffect;

    public AndroidPaint() {
        this(AndroidPaint_androidKt.m17642j());
    }

    public AndroidPaint(Paint paint) {
        this.internalPaint = paint;
        this._blendMode = BlendMode.INSTANCE.m17755B();
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: A */
    public void mo17609A(float f3) {
        AndroidPaint_androidKt.m17652t(this.internalPaint, f3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: B */
    public void mo17610B(int i3) {
        AndroidPaint_androidKt.m17654v(this.internalPaint, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: C */
    public void mo17611C(float f3) {
        AndroidPaint_androidKt.m17653u(this.internalPaint, f3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: D */
    public float mo17612D() {
        return AndroidPaint_androidKt.m17641i(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: E */
    public void mo17613E(int i3) {
        if (BlendMode.m17724F(this._blendMode, i3)) {
            return;
        }
        this._blendMode = i3;
        AndroidPaint_androidKt.m17644l(this.internalPaint, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: F */
    public void mo17614F(PathEffect pathEffect) {
        AndroidPaint_androidKt.m17648p(this.internalPaint, pathEffect);
        this.pathEffect = pathEffect;
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: G, reason: from getter */
    public PathEffect getPathEffect() {
        return this.pathEffect;
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: H */
    public void mo17616H(Shader shader) {
        this.internalShader = shader;
        AndroidPaint_androidKt.m17649q(this.internalPaint, shader);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: I */
    public void mo17617I(ColorFilter colorFilter) {
        this.internalColorFilter = colorFilter;
        AndroidPaint_androidKt.m17646n(this.internalPaint, colorFilter);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: J */
    public int mo17618J() {
        return AndroidPaint_androidKt.m17637e(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: a */
    public float mo17619a() {
        return AndroidPaint_androidKt.m17635c(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: b */
    public long mo17620b() {
        return AndroidPaint_androidKt.m17636d(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: c */
    public void mo17621c(float f3) {
        AndroidPaint_androidKt.m17643k(this.internalPaint, f3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: o, reason: from getter */
    public ColorFilter getInternalColorFilter() {
        return this.internalColorFilter;
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: q, reason: from getter */
    public int get_blendMode() {
        return this._blendMode;
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: r */
    public void mo17624r(int i3) {
        AndroidPaint_androidKt.m17650r(this.internalPaint, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: s */
    public void mo17625s(int i3) {
        AndroidPaint_androidKt.m17647o(this.internalPaint, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: t */
    public int mo17626t() {
        return AndroidPaint_androidKt.m17638f(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: u */
    public void mo17627u(int i3) {
        AndroidPaint_androidKt.m17651s(this.internalPaint, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: v */
    public void mo17628v(long j3) {
        AndroidPaint_androidKt.m17645m(this.internalPaint, j3);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: w */
    public int mo17629w() {
        return AndroidPaint_androidKt.m17639g(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: x */
    public float mo17630x() {
        return AndroidPaint_androidKt.m17640h(this.internalPaint);
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: y, reason: from getter */
    public Paint getInternalPaint() {
        return this.internalPaint;
    }

    @Override // androidx.compose.p005ui.graphics.Paint
    /* JADX INFO: renamed from: z, reason: from getter */
    public Shader getInternalShader() {
        return this.internalShader;
    }
}
