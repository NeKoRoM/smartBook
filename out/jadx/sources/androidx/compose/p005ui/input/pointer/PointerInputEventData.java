package androidx.compose.p005ui.input.pointer;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u001d\u0010\b\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u000e\u001a\u00020\r8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b \u0010+R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u001d\u0010\u0013\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b1\u0010#R\u001d\u0010\u0014\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b)\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventData;", "", "Landroidx/compose/ui/input/pointer/PointerId;", "id", "", "uptime", "Landroidx/compose/ui/geometry/Offset;", "positionOnScreen", C14170v8.h.f104147L, "", "down", "", "pressure", "Landroidx/compose/ui/input/pointer/PointerType;", "type", "activeHover", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "historical", "scrollDelta", "originalEventPosition", "<init>", "(JJJJZFIZLjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "c", "g", "f", "e", "Z", "()Z", "F", "h", "()F", "I", "j", "i", "Ljava/util/List;", "()Ljava/util/List;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PointerInputEventData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long uptime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long positionOnScreen;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long position;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean down;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final float pressure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int type;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final boolean activeHover;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final List historical;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final long scrollDelta;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final long originalEventPosition;

    private PointerInputEventData(long j3, long j4, long j5, long j6, boolean z2, float f3, int i3, boolean z3, List list, long j7, long j8) {
        this.id = j3;
        this.uptime = j4;
        this.positionOnScreen = j5;
        this.position = j6;
        this.down = z2;
        this.pressure = f3;
        this.type = i3;
        this.activeHover = z3;
        this.historical = list;
        this.scrollDelta = j7;
        this.originalEventPosition = j8;
    }

    public /* synthetic */ PointerInputEventData(long j3, long j4, long j5, long j6, boolean z2, float f3, int i3, boolean z3, List list, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, z2, f3, i3, z3, list, j7, j8);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getActiveHover() {
        return this.activeHover;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDown() {
        return this.down;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getHistorical() {
        return this.historical;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getOriginalEventPosition() {
        return this.originalEventPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) other;
        return PointerId.m19391d(this.id, pointerInputEventData.id) && this.uptime == pointerInputEventData.uptime && Offset.m17459j(this.positionOnScreen, pointerInputEventData.positionOnScreen) && Offset.m17459j(this.position, pointerInputEventData.position) && this.down == pointerInputEventData.down && Float.compare(this.pressure, pointerInputEventData.pressure) == 0 && PointerType.m19475h(this.type, pointerInputEventData.type) && this.activeHover == pointerInputEventData.activeHover && Intrinsics.m151739e(this.historical, pointerInputEventData.historical) && Offset.m17459j(this.scrollDelta, pointerInputEventData.scrollDelta) && Offset.m17459j(this.originalEventPosition, pointerInputEventData.originalEventPosition);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getPositionOnScreen() {
        return this.positionOnScreen;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getPressure() {
        return this.pressure;
    }

    public int hashCode() {
        return (((((((((((((((((((PointerId.m19392e(this.id) * 31) + AbstractC3742q.m42684a(this.uptime)) * 31) + Offset.m17464o(this.positionOnScreen)) * 31) + Offset.m17464o(this.position)) * 31) + AbstractC0536a.m3176a(this.down)) * 31) + Float.floatToIntBits(this.pressure)) * 31) + PointerType.m19476i(this.type)) * 31) + AbstractC0536a.m3176a(this.activeHover)) * 31) + this.historical.hashCode()) * 31) + Offset.m17464o(this.scrollDelta)) * 31) + Offset.m17464o(this.originalEventPosition);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getScrollDelta() {
        return this.scrollDelta;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getUptime() {
        return this.uptime;
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) PointerId.m19393f(this.id)) + ", uptime=" + this.uptime + ", positionOnScreen=" + ((Object) Offset.m17469t(this.positionOnScreen)) + ", position=" + ((Object) Offset.m17469t(this.position)) + ", down=" + this.down + ", pressure=" + this.pressure + ", type=" + ((Object) PointerType.m19477j(this.type)) + ", activeHover=" + this.activeHover + ", historical=" + this.historical + ", scrollDelta=" + ((Object) Offset.m17469t(this.scrollDelta)) + ", originalEventPosition=" + ((Object) Offset.m17469t(this.originalEventPosition)) + ')';
    }
}
