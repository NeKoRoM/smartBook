package androidx.compose.material3;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR1\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0019\u0010\u000eR\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010!\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b \u0010\u001eR$\u0010%\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R$\u0010'\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0015\"\u0004\b&\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m150671d2 = {"Landroidx/compose/material3/TimePickerStateImpl;", "Landroidx/compose/material3/TimePickerState;", "", "initialHour", "initialMinute", "", "is24Hour", "<init>", "(IIZ)V", "a", "Z", "i", "()Z", "set24hour", "(Z)V", "is24hour", "Landroidx/compose/material3/TimePickerSelectionMode;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "selection", "c", "isAfternoon", "Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/MutableIntState;", "getHourState", "()Landroidx/compose/runtime/MutableIntState;", "hourState", "getMinuteState", "minuteState", "value", "h", "g", "minute", "f", "hour", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TimePickerStateImpl implements TimePickerState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean is24hour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState selection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState isAfternoon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableIntState hourState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableIntState minuteState;

    public TimePickerStateImpl(int i3, int i4, boolean z2) {
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i4 < 0 || i4 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.is24hour = z2;
        this.selection = SnapshotStateKt__SnapshotStateKt.m15856e(TimePickerSelectionMode.m13354c(TimePickerSelectionMode.INSTANCE.m13361a()), null, 2, null);
        this.isAfternoon = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.valueOf(i3 >= 12), null, 2, null);
        this.hourState = SnapshotIntStateKt.m15798a(i3 % 12);
        this.minuteState = SnapshotIntStateKt.m15798a(i4);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: a */
    public int mo10747a() {
        return this.hourState.getIntValue() + (mo10748b() ? 12 : 0);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: b */
    public boolean mo10748b() {
        return ((Boolean) this.isAfternoon.getValue()).booleanValue();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: c */
    public void mo10749c(boolean z2) {
        this.isAfternoon.setValue(Boolean.valueOf(z2));
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: d */
    public void mo10750d(int i3) {
        this.selection.setValue(TimePickerSelectionMode.m13354c(i3));
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: e */
    public int mo10751e() {
        return ((TimePickerSelectionMode) this.selection.getValue()).getValue();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: f */
    public void mo10752f(int i3) {
        mo10749c(i3 >= 12);
        this.hourState.mo15326a(i3 % 12);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: g */
    public void mo10753g(int i3) {
        this.minuteState.mo15326a(i3);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: h */
    public int mo10754h() {
        return this.minuteState.getIntValue();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIs24hour() {
        return this.is24hour;
    }
}
