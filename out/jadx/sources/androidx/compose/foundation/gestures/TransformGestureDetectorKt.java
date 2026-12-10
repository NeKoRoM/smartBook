package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerEvent;", "", "e", "(Landroidx/compose/ui/input/pointer/PointerEvent;)F", "Landroidx/compose/ui/geometry/Offset;", "a", "(J)F", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/input/pointer/PointerEvent;)J", "", "useCurrent", "c", "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TransformGestureDetectorKt {
    /* JADX INFO: renamed from: a */
    private static final float m4826a(long j3) {
        if (Offset.m17462m(j3) == 0.0f && Offset.m17463n(j3) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Offset.m17462m(j3), Offset.m17463n(j3)))) * 180.0f) / 3.1415927f;
    }

    /* JADX INFO: renamed from: b */
    public static final long m4827b(PointerEvent pointerEvent, boolean z2) {
        long jM17474c = Offset.INSTANCE.m17474c();
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            PointerInputChange pointerInputChange = (PointerInputChange) changes.get(i4);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                jM17474c = Offset.m17467r(jM17474c, z2 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition());
                i3++;
            }
        }
        return i3 == 0 ? Offset.INSTANCE.m17473b() : Offset.m17457h(jM17474c, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final float m4828c(PointerEvent pointerEvent, boolean z2) {
        long jM4827b = m4827b(pointerEvent, z2);
        float fM17460k = 0.0f;
        if (Offset.m17459j(jM4827b, Offset.INSTANCE.m17473b())) {
            return 0.0f;
        }
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            PointerInputChange pointerInputChange = (PointerInputChange) changes.get(i4);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                fM17460k += Offset.m17460k(Offset.m17466q(z2 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition(), jM4827b));
                i3++;
            }
        }
        return fM17460k / i3;
    }

    /* JADX INFO: renamed from: d */
    public static final long m4829d(PointerEvent pointerEvent) {
        long jM4827b = m4827b(pointerEvent, true);
        Offset.Companion companion = Offset.INSTANCE;
        return Offset.m17459j(jM4827b, companion.m17473b()) ? companion.m17474c() : Offset.m17466q(jM4827b, m4827b(pointerEvent, false));
    }

    /* JADX INFO: renamed from: e */
    public static final float m4830e(PointerEvent pointerEvent) {
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = 1;
            if (i3 >= size) {
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) changes.get(i3);
            if (!pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) {
                i5 = 0;
            }
            i4 += i5;
            i3++;
        }
        if (i4 < 2) {
            return 0.0f;
        }
        long jM4827b = m4827b(pointerEvent, true);
        long jM4827b2 = m4827b(pointerEvent, false);
        List changes2 = pointerEvent.getChanges();
        int size2 = changes2.size();
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i6 = 0; i6 < size2; i6++) {
            PointerInputChange pointerInputChange2 = (PointerInputChange) changes2.get(i6);
            if (pointerInputChange2.getPressed() && pointerInputChange2.getPreviousPressed()) {
                long position = pointerInputChange2.getPosition();
                long jM17466q = Offset.m17466q(pointerInputChange2.getPreviousPosition(), jM4827b2);
                long jM17466q2 = Offset.m17466q(position, jM4827b);
                float fM4826a = m4826a(jM17466q2) - m4826a(jM17466q);
                float fM17460k = Offset.m17460k(Offset.m17467r(jM17466q2, jM17466q)) / 2.0f;
                if (fM4826a > 180.0f) {
                    fM4826a -= 360.0f;
                } else if (fM4826a < -180.0f) {
                    fM4826a += 360.0f;
                }
                f4 += fM4826a * fM17460k;
                f3 += fM17460k;
            }
        }
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return f4 / f3;
    }

    /* JADX INFO: renamed from: f */
    public static final float m4831f(PointerEvent pointerEvent) {
        float fM4828c = m4828c(pointerEvent, true);
        float fM4828c2 = m4828c(pointerEvent, false);
        if (fM4828c == 0.0f || fM4828c2 == 0.0f) {
            return 1.0f;
        }
        return fM4828c / fM4828c2;
    }
}
