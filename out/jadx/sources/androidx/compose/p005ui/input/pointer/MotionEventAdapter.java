package androidx.compose.p005ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010!R \u0010(\u001a\u00020#8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00062"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "", "a", "(Landroid/view/MotionEvent;)V", "h", "", "pointerId", "", "g", "(Landroid/view/MotionEvent;I)Z", "motionEventPointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "f", "(I)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/input/pointer/PositionCalculator;", "positionCalculator", "index", "pressed", "Landroidx/compose/ui/input/pointer/PointerInputEventData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/input/pointer/PositionCalculator;Landroid/view/MotionEvent;IZ)Landroidx/compose/ui/input/pointer/PointerInputEventData;", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "c", "(Landroid/view/MotionEvent;Landroidx/compose/ui/input/pointer/PositionCalculator;)Landroidx/compose/ui/input/pointer/PointerInputEvent;", "e", "(I)V", "", "J", "nextId", "Landroid/util/SparseLongArray;", "Landroid/util/SparseLongArray;", "getMotionEventToComposePointerIdMap$ui_release", "()Landroid/util/SparseLongArray;", "getMotionEventToComposePointerIdMap$ui_release$annotations", "motionEventToComposePointerIdMap", "Landroid/util/SparseBooleanArray;", "Landroid/util/SparseBooleanArray;", "activeHoverIds", "", "Ljava/util/List;", "pointers", "I", "previousToolType", "previousSource", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MotionEventAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long nextId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SparseBooleanArray activeHoverIds = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List pointers = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int previousToolType = -1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int previousSource = -1;

    /* JADX INFO: renamed from: a */
    private final void m19287a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
                long j3 = this.nextId;
                this.nextId = 1 + j3;
                sparseLongArray.put(pointerId, j3);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.motionEventToComposePointerIdMap;
            long j4 = this.nextId;
            this.nextId = 1 + j4;
            sparseLongArray2.put(pointerId2, j4);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.activeHoverIds.put(pointerId2, true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m19288b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.previousToolType && source == this.previousSource) {
            return;
        }
        this.previousToolType = toolType;
        this.previousSource = source;
        this.activeHoverIds.clear();
        this.motionEventToComposePointerIdMap.clear();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX INFO: renamed from: d */
    private final PointerInputEventData m19289d(PositionCalculator positionCalculator, MotionEvent motionEvent, int index, boolean pressed) {
        long j3;
        long jMo19486z;
        long jM19295a;
        long jMo19484m;
        int toolType;
        int iM19483e;
        int historySize;
        int i3;
        long jM17474c;
        float historicalX;
        long jM19290f = m19290f(motionEvent.getPointerId(index));
        float pressure = motionEvent.getPressure(index);
        long jM17475a = OffsetKt.m17475a(motionEvent.getX(index), motionEvent.getY(index));
        long jM17456g = Offset.m17456g(jM17475a, 0.0f, 0.0f, 3, null);
        if (index != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                jM19295a = MotionEventHelper.f27792a.m19295a(motionEvent, index);
                jMo19484m = positionCalculator.mo19484m(jM19295a);
            } else {
                j3 = jM17475a;
                jMo19486z = positionCalculator.mo19486z(jM17475a);
            }
            toolType = motionEvent.getToolType(index);
            if (toolType != 0) {
                iM19483e = PointerType.INSTANCE.m19483e();
            } else if (toolType != 1) {
                iM19483e = PointerType.INSTANCE.m19482d();
            } else if (toolType != 2) {
                iM19483e = PointerType.INSTANCE.m19481c();
            } else if (toolType != 3) {
                iM19483e = PointerType.INSTANCE.m19480b();
            } else if (toolType != 4) {
                iM19483e = PointerType.INSTANCE.m19483e();
            } else {
                iM19483e = PointerType.INSTANCE.m19479a();
            }
            int i4 = iM19483e;
            ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            for (i3 = 0; i3 < historySize; i3++) {
                historicalX = motionEvent.getHistoricalX(index, i3);
                float historicalY = motionEvent.getHistoricalY(index, i3);
                if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                    long jM17475a2 = OffsetKt.m17475a(historicalX, historicalY);
                    arrayList.add(new HistoricalChange(motionEvent.getHistoricalEventTime(i3), jM17475a2, jM17475a2, null));
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                jM17474c = OffsetKt.m17475a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                jM17474c = Offset.INSTANCE.m17474c();
            }
            long j4 = jM17474c;
            return new PointerInputEventData(jM19290f, motionEvent.getEventTime(), jMo19486z, j3, pressed, pressure, i4, this.activeHoverIds.get(motionEvent.getPointerId(index), false), arrayList, j4, jM17456g, null);
        }
        jM19295a = OffsetKt.m17475a(motionEvent.getRawX(), motionEvent.getRawY());
        jMo19484m = positionCalculator.mo19484m(jM19295a);
        jMo19486z = jM19295a;
        j3 = jMo19484m;
        toolType = motionEvent.getToolType(index);
        if (toolType != 0) {
            iM19483e = PointerType.INSTANCE.m19483e();
        } else if (toolType != 1) {
            iM19483e = PointerType.INSTANCE.m19482d();
        } else if (toolType != 2) {
            iM19483e = PointerType.INSTANCE.m19481c();
        } else if (toolType != 3) {
            iM19483e = PointerType.INSTANCE.m19480b();
        } else if (toolType != 4) {
            iM19483e = PointerType.INSTANCE.m19483e();
        } else {
            iM19483e = PointerType.INSTANCE.m19479a();
        }
        int i5 = iM19483e;
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        while (i3 < historySize) {
            historicalX = motionEvent.getHistoricalX(index, i3);
            float historicalY2 = motionEvent.getHistoricalY(index, i3);
            if (Float.isInfinite(historicalX)) {
            }
        }
        if (motionEvent.getActionMasked() == 8) {
            jM17474c = OffsetKt.m17475a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
        } else {
            jM17474c = Offset.INSTANCE.m17474c();
        }
        long j5 = jM17474c;
        return new PointerInputEventData(jM19290f, motionEvent.getEventTime(), jMo19486z, j3, pressed, pressure, i5, this.activeHoverIds.get(motionEvent.getPointerId(index), false), arrayList2, j5, jM17456g, null);
    }

    /* JADX INFO: renamed from: f */
    private final long m19290f(int motionEventPointerId) {
        long jValueAt;
        int iIndexOfKey = this.motionEventToComposePointerIdMap.indexOfKey(motionEventPointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = this.motionEventToComposePointerIdMap.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.nextId;
            this.nextId = 1 + jValueAt;
            this.motionEventToComposePointerIdMap.put(motionEventPointerId, jValueAt);
        }
        return PointerId.m19389b(jValueAt);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m19291g(MotionEvent motionEvent, int i3) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i4 = 0; i4 < pointerCount; i4++) {
            if (motionEvent.getPointerId(i4) == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private final void m19292h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.activeHoverIds.get(pointerId, false)) {
                this.motionEventToComposePointerIdMap.delete(pointerId);
                this.activeHoverIds.delete(pointerId);
            }
        }
        if (this.motionEventToComposePointerIdMap.size() > motionEvent.getPointerCount()) {
            for (int size = this.motionEventToComposePointerIdMap.size() - 1; -1 < size; size--) {
                int iKeyAt = this.motionEventToComposePointerIdMap.keyAt(size);
                if (!m19291g(motionEvent, iKeyAt)) {
                    this.motionEventToComposePointerIdMap.removeAt(size);
                    this.activeHoverIds.delete(iKeyAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final PointerInputEvent m19293c(MotionEvent motionEvent, PositionCalculator positionCalculator) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.motionEventToComposePointerIdMap.clear();
            this.activeHoverIds.clear();
            return null;
        }
        m19288b(motionEvent);
        m19287a(motionEvent);
        boolean z2 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z3 = actionMasked == 8;
        if (z2) {
            this.activeHoverIds.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        this.pointers.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i3 = 0;
        while (i3 < pointerCount) {
            this.pointers.add(m19289d(positionCalculator, motionEvent, i3, (z2 || i3 == actionIndex || (z3 && motionEvent.getButtonState() == 0)) ? false : true));
            i3++;
        }
        m19292h(motionEvent);
        return new PointerInputEvent(motionEvent.getEventTime(), this.pointers, motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m19294e(int pointerId) {
        this.activeHoverIds.delete(pointerId);
        this.motionEventToComposePointerIdMap.delete(pointerId);
    }
}
