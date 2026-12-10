package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0092\u0001\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R1\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR1\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR1\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR1\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR1\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b(\u0010\u001dR1\u0010\b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR1\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b-\u0010\u001dR1\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b/\u0010\u001dR1\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b1\u0010\u001dR1\u0010\f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b'\u0010\u001b\"\u0004\b2\u0010\u001dR1\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b3\u0010\u001dR1\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b4\u0010\u001dR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b5\u00106\"\u0004\b7\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m150671d2 = {"Landroidx/compose/material/Colors;", "", "Landroidx/compose/ui/graphics/Color;", "primary", "primaryVariant", C14170v8.h.f104161Y, "secondaryVariant", C23480G2.f163257g, "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "", "isLight", "<init>", "(JJJJJJJJJJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJJJJJJZ)Landroidx/compose/material/Colors;", "", "toString", "()Ljava/lang/String;", "<set-?>", "Landroidx/compose/runtime/MutableState;", "j", "()J", "x", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "y", "c", "l", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "m", "A", "e", TtmlNode.TAG_P, "f", C13832nb.f102296q, "B", "g", CampaignEx.JSON_KEY_AD_Q, "h", "u", "i", "v", "s", "w", "t", "o", "()Z", "r", "(Z)V", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Colors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState primary;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState primaryVariant;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState secondary;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState secondaryVariant;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState background;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState surface;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState error;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState onPrimary;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState onSecondary;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableState onBackground;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState onSurface;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState onError;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState isLight;

    private Colors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z2) {
        this.primary = SnapshotStateKt.m15826i(Color.m17822h(j3), SnapshotStateKt.m15834q());
        this.primaryVariant = SnapshotStateKt.m15826i(Color.m17822h(j4), SnapshotStateKt.m15834q());
        this.secondary = SnapshotStateKt.m15826i(Color.m17822h(j5), SnapshotStateKt.m15834q());
        this.secondaryVariant = SnapshotStateKt.m15826i(Color.m17822h(j6), SnapshotStateKt.m15834q());
        this.background = SnapshotStateKt.m15826i(Color.m17822h(j7), SnapshotStateKt.m15834q());
        this.surface = SnapshotStateKt.m15826i(Color.m17822h(j8), SnapshotStateKt.m15834q());
        this.error = SnapshotStateKt.m15826i(Color.m17822h(j9), SnapshotStateKt.m15834q());
        this.onPrimary = SnapshotStateKt.m15826i(Color.m17822h(j10), SnapshotStateKt.m15834q());
        this.onSecondary = SnapshotStateKt.m15826i(Color.m17822h(j11), SnapshotStateKt.m15834q());
        this.onBackground = SnapshotStateKt.m15826i(Color.m17822h(j12), SnapshotStateKt.m15834q());
        this.onSurface = SnapshotStateKt.m15826i(Color.m17822h(j13), SnapshotStateKt.m15834q());
        this.onError = SnapshotStateKt.m15826i(Color.m17822h(j14), SnapshotStateKt.m15834q());
        this.isLight = SnapshotStateKt.m15826i(Boolean.valueOf(z2), SnapshotStateKt.m15834q());
    }

    public /* synthetic */ Colors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, z2);
    }

    /* JADX INFO: renamed from: A */
    public final void m9406A(long j3) {
        this.secondaryVariant.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: B */
    public final void m9407B(long j3) {
        this.surface.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: a */
    public final Colors m9408a(long primary, long primaryVariant, long secondary, long secondaryVariant, long background, long surface, long error, long onPrimary, long onSecondary, long onBackground, long onSurface, long onError, boolean isLight) {
        return new Colors(primary, primaryVariant, secondary, secondaryVariant, background, surface, error, onPrimary, onSecondary, onBackground, onSurface, onError, isLight, null);
    }

    /* JADX INFO: renamed from: c */
    public final long m9409c() {
        return ((Color) this.background.getValue()).getValue();
    }

    /* JADX INFO: renamed from: d */
    public final long m9410d() {
        return ((Color) this.error.getValue()).getValue();
    }

    /* JADX INFO: renamed from: e */
    public final long m9411e() {
        return ((Color) this.onBackground.getValue()).getValue();
    }

    /* JADX INFO: renamed from: f */
    public final long m9412f() {
        return ((Color) this.onError.getValue()).getValue();
    }

    /* JADX INFO: renamed from: g */
    public final long m9413g() {
        return ((Color) this.onPrimary.getValue()).getValue();
    }

    /* JADX INFO: renamed from: h */
    public final long m9414h() {
        return ((Color) this.onSecondary.getValue()).getValue();
    }

    /* JADX INFO: renamed from: i */
    public final long m9415i() {
        return ((Color) this.onSurface.getValue()).getValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m9416j() {
        return ((Color) this.primary.getValue()).getValue();
    }

    /* JADX INFO: renamed from: k */
    public final long m9417k() {
        return ((Color) this.primaryVariant.getValue()).getValue();
    }

    /* JADX INFO: renamed from: l */
    public final long m9418l() {
        return ((Color) this.secondary.getValue()).getValue();
    }

    /* JADX INFO: renamed from: m */
    public final long m9419m() {
        return ((Color) this.secondaryVariant.getValue()).getValue();
    }

    /* JADX INFO: renamed from: n */
    public final long m9420n() {
        return ((Color) this.surface.getValue()).getValue();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m9421o() {
        return ((Boolean) this.isLight.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: p */
    public final void m9422p(long j3) {
        this.background.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: q */
    public final void m9423q(long j3) {
        this.error.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: r */
    public final void m9424r(boolean z2) {
        this.isLight.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: s */
    public final void m9425s(long j3) {
        this.onBackground.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: t */
    public final void m9426t(long j3) {
        this.onError.setValue(Color.m17822h(j3));
    }

    public String toString() {
        return "Colors(primary=" + ((Object) Color.m17835u(m9416j())) + ", primaryVariant=" + ((Object) Color.m17835u(m9417k())) + ", secondary=" + ((Object) Color.m17835u(m9418l())) + ", secondaryVariant=" + ((Object) Color.m17835u(m9419m())) + ", background=" + ((Object) Color.m17835u(m9409c())) + ", surface=" + ((Object) Color.m17835u(m9420n())) + ", error=" + ((Object) Color.m17835u(m9410d())) + ", onPrimary=" + ((Object) Color.m17835u(m9413g())) + ", onSecondary=" + ((Object) Color.m17835u(m9414h())) + ", onBackground=" + ((Object) Color.m17835u(m9411e())) + ", onSurface=" + ((Object) Color.m17835u(m9415i())) + ", onError=" + ((Object) Color.m17835u(m9412f())) + ", isLight=" + m9421o() + ')';
    }

    /* JADX INFO: renamed from: u */
    public final void m9427u(long j3) {
        this.onPrimary.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: v */
    public final void m9428v(long j3) {
        this.onSecondary.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: w */
    public final void m9429w(long j3) {
        this.onSurface.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: x */
    public final void m9430x(long j3) {
        this.primary.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: y */
    public final void m9431y(long j3) {
        this.primaryVariant.setValue(Color.m17822h(j3));
    }

    /* JADX INFO: renamed from: z */
    public final void m9432z(long j3) {
        this.secondary.setValue(Color.m17822h(j3));
    }
}
