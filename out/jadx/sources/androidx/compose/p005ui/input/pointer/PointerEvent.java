package androidx.compose.p005ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u00020\u00148\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0019\u001a\u00020\u00178\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\fR0\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n8\u0006@@X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerEvent;", "", "", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "changes", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "internalPointerEvent", "<init>", "(Ljava/util/List;Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "(Ljava/util/List;)V", "Landroidx/compose/ui/input/pointer/PointerEventType;", "a", "()I", "Ljava/util/List;", "c", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "Landroidx/compose/ui/input/pointer/PointerButtons;", "I", "buttons", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getKeyboardModifiers-k7X9c1A", "keyboardModifiers", "<set-?>", "e", "f", "g", "(I)V", "type", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "motionEvent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PointerEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List changes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InternalPointerEvent internalPointerEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int buttons;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int keyboardModifiers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int type;

    public PointerEvent(List list) {
        this(list, null);
    }

    public PointerEvent(List list, InternalPointerEvent internalPointerEvent) {
        this.changes = list;
        this.internalPointerEvent = internalPointerEvent;
        MotionEvent motionEventM19319e = m19319e();
        this.buttons = PointerButtons.m19310a(motionEventM19319e != null ? motionEventM19319e.getButtonState() : 0);
        MotionEvent motionEventM19319e2 = m19319e();
        this.keyboardModifiers = PointerKeyboardModifiers.m19463b(motionEventM19319e2 != null ? motionEventM19319e2.getMetaState() : 0);
        this.type = m19315a();
    }

    /* JADX INFO: renamed from: a */
    private final int m19315a() {
        MotionEvent motionEventM19319e = m19319e();
        if (motionEventM19319e == null) {
            List list = this.changes;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                PointerInputChange pointerInputChange = (PointerInputChange) list.get(i3);
                if (PointerEventKt.m19325d(pointerInputChange)) {
                    return PointerEventType.INSTANCE.m19351e();
                }
                if (PointerEventKt.m19323b(pointerInputChange)) {
                    return PointerEventType.INSTANCE.m19350d();
                }
            }
            return PointerEventType.INSTANCE.m19349c();
        }
        int actionMasked = motionEventM19319e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return PointerEventType.INSTANCE.m19352f();
                        case 9:
                            return PointerEventType.INSTANCE.m19347a();
                        case 10:
                            return PointerEventType.INSTANCE.m19348b();
                        default:
                            return PointerEventType.INSTANCE.m19353g();
                    }
                }
                return PointerEventType.INSTANCE.m19349c();
            }
            return PointerEventType.INSTANCE.m19351e();
        }
        return PointerEventType.INSTANCE.m19350d();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getButtons() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getChanges() {
        return this.changes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InternalPointerEvent getInternalPointerEvent() {
        return this.internalPointerEvent;
    }

    /* JADX INFO: renamed from: e */
    public final MotionEvent m19319e() {
        InternalPointerEvent internalPointerEvent = this.internalPointerEvent;
        if (internalPointerEvent != null) {
            return internalPointerEvent.m19284c();
        }
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: g */
    public final void m19321g(int i3) {
        this.type = i3;
    }
}
