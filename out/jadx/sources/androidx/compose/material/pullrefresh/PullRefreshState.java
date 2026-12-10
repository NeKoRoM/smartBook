package androidx.compose.material.pullrefresh;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.material.ExperimentalMaterialApi;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\bR+\u0010*\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0012R+\u0010.\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010\u0015R+\u00101\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010+\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\u0015R+\u00104\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010+\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\u0015R+\u00107\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b5\u0010\b\"\u0004\b6\u0010\u0015R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0011\u0010=\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b<\u0010\bR\u0014\u0010\u000f\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010(R\u0014\u0010?\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\b¨\u0006A"}, m150671d2 = {"Landroidx/compose/material/pullrefresh/PullRefreshState;", "", "", "offset", "Lkotlinx/coroutines/Job;", "e", "(F)Lkotlinx/coroutines/Job;", "f", "()F", "pullDelta", CampaignEx.JSON_KEY_AD_Q, "(F)F", "velocity", "r", "", "refreshing", "", "t", "(Z)V", "threshold", "v", "(F)V", "refreshingOffset", "u", "Lkotlinx/coroutines/CoroutineScope;", "a", "Lkotlinx/coroutines/CoroutineScope;", "animationScope", "Landroidx/compose/runtime/State;", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/State;", "onRefreshState", "c", "g", "adjustedDistancePulled", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", C13832nb.f102296q, "()Z", "x", "_refreshing", "Landroidx/compose/runtime/MutableFloatState;", "m", "w", "_position", "h", "s", "distancePulled", TtmlNode.TAG_P, "z", "_threshold", "o", "y", "_refreshingOffset", "Landroidx/compose/foundation/MutatorMutex;", "i", "Landroidx/compose/foundation/MutatorMutex;", "mutatorMutex", "j", NotificationCompat.CATEGORY_PROGRESS, CampaignEx.JSON_KEY_AD_K, C14170v8.h.f104147L, "l", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalMaterialApi
@SourceDebugExtension
public final class PullRefreshState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope animationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final State onRefreshState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final State adjustedDistancePulled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState _refreshing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableFloatState _position;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableFloatState distancePulled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableFloatState _threshold;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableFloatState _refreshingOffset;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutatorMutex mutatorMutex;

    /* JADX INFO: renamed from: e */
    private final Job m10576e(float offset) {
        return BuildersKt__Builders_commonKt.m158294d(this.animationScope, null, null, new PullRefreshState$animateIndicatorTo$1(this, offset, null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    private final float m10577f() {
        if (m10578g() <= m10592l()) {
            return m10578g();
        }
        float fAbs = Math.abs(m10590j()) - 1.0f;
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        }
        if (fAbs > 2.0f) {
            fAbs = 2.0f;
        }
        return m10592l() + (m10592l() * (fAbs - (((float) Math.pow(fAbs, 2)) / 4)));
    }

    /* JADX INFO: renamed from: g */
    private final float m10578g() {
        return ((Number) this.adjustedDistancePulled.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final float m10579h() {
        return this.distancePulled.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final float m10580m() {
        return this._position.mo15227c();
    }

    /* JADX INFO: renamed from: n */
    private final boolean m10581n() {
        return ((Boolean) this._refreshing.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    private final float m10582o() {
        return this._refreshingOffset.mo15227c();
    }

    /* JADX INFO: renamed from: p */
    private final float m10583p() {
        return this._threshold.mo15227c();
    }

    /* JADX INFO: renamed from: s */
    private final void m10584s(float f3) {
        this.distancePulled.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m10585w(float f3) {
        this._position.mo15325o(f3);
    }

    /* JADX INFO: renamed from: x */
    private final void m10586x(boolean z2) {
        this._refreshing.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: y */
    private final void m10587y(float f3) {
        this._refreshingOffset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: z */
    private final void m10588z(float f3) {
        this._threshold.mo15325o(f3);
    }

    /* JADX INFO: renamed from: i */
    public final float m10589i() {
        return m10580m();
    }

    /* JADX INFO: renamed from: j */
    public final float m10590j() {
        return m10578g() / m10592l();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10591k() {
        return m10581n();
    }

    /* JADX INFO: renamed from: l */
    public final float m10592l() {
        return m10583p();
    }

    /* JADX INFO: renamed from: q */
    public final float m10593q(float pullDelta) {
        if (m10581n()) {
            return 0.0f;
        }
        float fC = RangesKt.m151902c(m10579h() + pullDelta, 0.0f);
        float fM10579h = fC - m10579h();
        m10584s(fC);
        m10585w(m10577f());
        return fM10579h;
    }

    /* JADX INFO: renamed from: r */
    public final float m10594r(float velocity) {
        if (m10591k()) {
            return 0.0f;
        }
        if (m10578g() > m10592l()) {
            ((Function0) this.onRefreshState.getValue()).invoke();
        }
        m10576e(0.0f);
        if (m10579h() == 0.0f || velocity < 0.0f) {
            velocity = 0.0f;
        }
        m10584s(0.0f);
        return velocity;
    }

    /* JADX INFO: renamed from: t */
    public final void m10595t(boolean refreshing) {
        if (m10581n() != refreshing) {
            m10586x(refreshing);
            m10584s(0.0f);
            m10576e(refreshing ? m10582o() : 0.0f);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m10596u(float refreshingOffset) {
        if (m10582o() == refreshingOffset) {
            return;
        }
        m10587y(refreshingOffset);
        if (m10591k()) {
            m10576e(refreshingOffset);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m10597v(float threshold) {
        m10588z(threshold);
    }
}
