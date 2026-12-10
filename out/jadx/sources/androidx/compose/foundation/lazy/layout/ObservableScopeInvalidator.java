package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081@\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014\u0088\u0001\u0004\u0092\u0001\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "", "Landroidx/compose/runtime/MutableState;", "", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/MutableState;)Landroidx/compose/runtime/MutableState;", "a", "(Landroidx/compose/runtime/MutableState;)V", "f", "", "g", "(Landroidx/compose/runtime/MutableState;)Ljava/lang/String;", "", "e", "(Landroidx/compose/runtime/MutableState;)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/MutableState;Ljava/lang/Object;)Z", "Landroidx/compose/runtime/MutableState;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class ObservableScopeInvalidator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState state;

    /* JADX INFO: renamed from: a */
    public static final void m6359a(MutableState mutableState) {
        mutableState.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static MutableState m6360b(MutableState mutableState) {
        return mutableState;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ MutableState m6361c(MutableState mutableState, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            mutableState = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
        }
        return m6360b(mutableState);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6362d(MutableState mutableState, Object obj) {
        return (obj instanceof ObservableScopeInvalidator) && Intrinsics.m151739e(mutableState, ((ObservableScopeInvalidator) obj).getState());
    }

    /* JADX INFO: renamed from: e */
    public static int m6363e(MutableState mutableState) {
        return mutableState.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static final void m6364f(MutableState mutableState) {
        mutableState.setValue(Unit.f175455a);
    }

    /* JADX INFO: renamed from: g */
    public static String m6365g(MutableState mutableState) {
        return "ObservableScopeInvalidator(state=" + mutableState + ')';
    }

    public boolean equals(Object obj) {
        return m6362d(this.state, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ MutableState getState() {
        return this.state;
    }

    public int hashCode() {
        return m6363e(this.state);
    }

    public String toString() {
        return m6365g(this.state);
    }
}
