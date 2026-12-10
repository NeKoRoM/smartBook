package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import androidx.compose.p005ui.unit.IntSize;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\rJ\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\rJ\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\rJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\nJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\nJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\nJ\u0018\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0018\u00103\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u0018\u00104\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0018\u00105\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010-R\u001a\u00108\u001a\u00020\u000b*\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\u00020\u000b*\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, m150671d2 = {"Landroidx/compose/foundation/EdgeEffectWrapper;", "", "Landroid/content/Context;", "context", "", "glowColor", "<init>", "(Landroid/content/Context;I)V", "Landroid/widget/EdgeEffect;", "e", "()Landroid/widget/EdgeEffect;", "", "A", "()Z", CampaignEx.JSON_KEY_AD_Q, "t", "w", "z", TtmlNode.TAG_P, "s", "v", "y", "o", "r", "u", "l", "f", "h", "j", "m", "g", "i", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/unit/IntSize;", "size", "", "B", "(J)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/EdgeEffect;", "topEffect", "bottomEffect", "leftEffect", "rightEffect", "topEffectNegation", "bottomEffectNegation", "leftEffectNegation", "rightEffectNegation", "x", "(Landroid/widget/EdgeEffect;)Z", "isStretched", C13832nb.f102296q, "isAnimating", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class EdgeEffectWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int glowColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long size = IntSize.INSTANCE.m23641a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private EdgeEffect topEffect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private EdgeEffect bottomEffect;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private EdgeEffect leftEffect;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private EdgeEffect rightEffect;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private EdgeEffect topEffectNegation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private EdgeEffect bottomEffectNegation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private EdgeEffect leftEffectNegation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private EdgeEffect rightEffectNegation;

    public EdgeEffectWrapper(Context context, int i3) {
        this.context = context;
        this.glowColor = i3;
    }

    /* JADX INFO: renamed from: e */
    private final EdgeEffect m4025e() {
        EdgeEffect edgeEffectM4016a = EdgeEffectCompat.f5772a.m4016a(this.context);
        edgeEffectM4016a.setColor(this.glowColor);
        if (!IntSize.m23635e(this.size, IntSize.INSTANCE.m23641a())) {
            edgeEffectM4016a.setSize(IntSize.m23637g(this.size), IntSize.m23636f(this.size));
        }
        return edgeEffectM4016a;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m4026n(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* JADX INFO: renamed from: x */
    private final boolean m4027x(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(EdgeEffectCompat.f5772a.m4017b(edgeEffect) == 0.0f);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m4028A() {
        return m4027x(this.topEffect);
    }

    /* JADX INFO: renamed from: B */
    public final void m4029B(long size) {
        this.size = size;
        EdgeEffect edgeEffect = this.topEffect;
        if (edgeEffect != null) {
            edgeEffect.setSize(IntSize.m23637g(size), IntSize.m23636f(size));
        }
        EdgeEffect edgeEffect2 = this.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.setSize(IntSize.m23637g(size), IntSize.m23636f(size));
        }
        EdgeEffect edgeEffect3 = this.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.setSize(IntSize.m23636f(size), IntSize.m23637g(size));
        }
        EdgeEffect edgeEffect4 = this.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.setSize(IntSize.m23636f(size), IntSize.m23637g(size));
        }
        EdgeEffect edgeEffect5 = this.topEffectNegation;
        if (edgeEffect5 != null) {
            edgeEffect5.setSize(IntSize.m23637g(size), IntSize.m23636f(size));
        }
        EdgeEffect edgeEffect6 = this.bottomEffectNegation;
        if (edgeEffect6 != null) {
            edgeEffect6.setSize(IntSize.m23637g(size), IntSize.m23636f(size));
        }
        EdgeEffect edgeEffect7 = this.leftEffectNegation;
        if (edgeEffect7 != null) {
            edgeEffect7.setSize(IntSize.m23636f(size), IntSize.m23637g(size));
        }
        EdgeEffect edgeEffect8 = this.rightEffectNegation;
        if (edgeEffect8 != null) {
            edgeEffect8.setSize(IntSize.m23636f(size), IntSize.m23637g(size));
        }
    }

    /* JADX INFO: renamed from: f */
    public final EdgeEffect m4030f() {
        EdgeEffect edgeEffect = this.bottomEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.bottomEffect = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: g */
    public final EdgeEffect m4031g() {
        EdgeEffect edgeEffect = this.bottomEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.bottomEffectNegation = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: h */
    public final EdgeEffect m4032h() {
        EdgeEffect edgeEffect = this.leftEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.leftEffect = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: i */
    public final EdgeEffect m4033i() {
        EdgeEffect edgeEffect = this.leftEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.leftEffectNegation = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: j */
    public final EdgeEffect m4034j() {
        EdgeEffect edgeEffect = this.rightEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.rightEffect = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: k */
    public final EdgeEffect m4035k() {
        EdgeEffect edgeEffect = this.rightEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.rightEffectNegation = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: l */
    public final EdgeEffect m4036l() {
        EdgeEffect edgeEffect = this.topEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.topEffect = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: m */
    public final EdgeEffect m4037m() {
        EdgeEffect edgeEffect = this.topEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4025e = m4025e();
        this.topEffectNegation = edgeEffectM4025e;
        return edgeEffectM4025e;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4038o() {
        return m4026n(this.bottomEffect);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4039p() {
        return m4027x(this.bottomEffectNegation);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m4040q() {
        return m4027x(this.bottomEffect);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m4041r() {
        return m4026n(this.leftEffect);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4042s() {
        return m4027x(this.leftEffectNegation);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4043t() {
        return m4027x(this.leftEffect);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4044u() {
        return m4026n(this.rightEffect);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m4045v() {
        return m4027x(this.rightEffectNegation);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4046w() {
        return m4027x(this.rightEffect);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m4047y() {
        return m4026n(this.topEffect);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m4048z() {
        return m4027x(this.topEffectNegation);
    }
}
