package androidx.compose.p005ui.graphics;

import android.graphics.Shader;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\f8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00128&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00188&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u001e\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\"\u0010\"\u001a\u00020\u001f8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\"\u0010&\u001a\u00020#8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010)\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\"\u0010-\u001a\u00020*8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R$\u00104\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010:\u001a\u0004\u0018\u0001058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/Paint;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "y", "()Landroid/graphics/Paint;", "", "a", "()F", "c", "(F)V", "alpha", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "v", "(J)V", "color", "Landroidx/compose/ui/graphics/BlendMode;", CampaignEx.JSON_KEY_AD_Q, "()I", "E", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/PaintingStyle;", "getStyle-TiuSbCo", "B", TtmlNode.TAG_STYLE, "D", "C", "strokeWidth", "Landroidx/compose/ui/graphics/StrokeCap;", "t", "r", "strokeCap", "Landroidx/compose/ui/graphics/StrokeJoin;", "w", "u", "strokeJoin", "x", "A", "strokeMiterLimit", "Landroidx/compose/ui/graphics/FilterQuality;", "J", "s", "filterQuality", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "z", "()Landroid/graphics/Shader;", "H", "(Landroid/graphics/Shader;)V", "shader", "Landroidx/compose/ui/graphics/ColorFilter;", "o", "()Landroidx/compose/ui/graphics/ColorFilter;", "I", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "Landroidx/compose/ui/graphics/PathEffect;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/compose/ui/graphics/PathEffect;", "F", "(Landroidx/compose/ui/graphics/PathEffect;)V", "pathEffect", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Paint {
    /* JADX INFO: renamed from: A */
    void mo17609A(float f3);

    /* JADX INFO: renamed from: B */
    void mo17610B(int i3);

    /* JADX INFO: renamed from: C */
    void mo17611C(float f3);

    /* JADX INFO: renamed from: D */
    float mo17612D();

    /* JADX INFO: renamed from: E */
    void mo17613E(int i3);

    /* JADX INFO: renamed from: F */
    void mo17614F(PathEffect pathEffect);

    /* JADX INFO: renamed from: G */
    PathEffect mo17615G();

    /* JADX INFO: renamed from: H */
    void mo17616H(Shader shader);

    /* JADX INFO: renamed from: I */
    void mo17617I(ColorFilter colorFilter);

    /* JADX INFO: renamed from: J */
    int mo17618J();

    /* JADX INFO: renamed from: a */
    float mo17619a();

    /* JADX INFO: renamed from: b */
    long mo17620b();

    /* JADX INFO: renamed from: c */
    void mo17621c(float f3);

    /* JADX INFO: renamed from: o */
    ColorFilter mo17622o();

    /* JADX INFO: renamed from: q */
    int mo17623q();

    /* JADX INFO: renamed from: r */
    void mo17624r(int i3);

    /* JADX INFO: renamed from: s */
    void mo17625s(int i3);

    /* JADX INFO: renamed from: t */
    int mo17626t();

    /* JADX INFO: renamed from: u */
    void mo17627u(int i3);

    /* JADX INFO: renamed from: v */
    void mo17628v(long j3);

    /* JADX INFO: renamed from: w */
    int mo17629w();

    /* JADX INFO: renamed from: x */
    float mo17630x();

    /* JADX INFO: renamed from: y */
    android.graphics.Paint mo17631y();

    /* JADX INFO: renamed from: z */
    Shader mo17632z();
}
