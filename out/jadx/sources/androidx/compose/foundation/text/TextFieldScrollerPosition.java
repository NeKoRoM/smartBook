package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Stable
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0001\u0018\u0000 -2\u00020\u0001:\u00011B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R+\u0010 \u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010#\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010$R(\u0010+\u001a\u00020\u00158\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m150671d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "", "Landroidx/compose/foundation/gestures/Orientation;", "initialOrientation", "", "initial", "<init>", "(Landroidx/compose/foundation/gestures/Orientation;F)V", "orientation", "Landroidx/compose/ui/geometry/Rect;", "cursorRect", "", "containerSize", "textFieldSize", "", "j", "(Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/geometry/Rect;II)V", "cursorStart", "cursorEnd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFI)V", "Landroidx/compose/ui/text/TextRange;", "selection", "e", "(J)I", "<set-?>", "a", "Landroidx/compose/runtime/MutableFloatState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "h", "(F)V", "offset", "c", "g", "maximum", "Landroidx/compose/ui/geometry/Rect;", "previousCursorRect", "J", "getPreviousSelection-d9O1mEE", "()J", "i", "(J)V", "previousSelection", "Landroidx/compose/runtime/MutableState;", "f", "()Landroidx/compose/foundation/gestures/Orientation;", "setOrientation", "(Landroidx/compose/foundation/gestures/Orientation;)V", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldScrollerPosition {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final Saver f10453g = ListSaverKt.m16547a(new Function2<SaverScope, TextFieldScrollerPosition, List<? extends Object>>() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, TextFieldScrollerPosition textFieldScrollerPosition) {
            return CollectionsKt.m151045q(Float.valueOf(textFieldScrollerPosition.m7323d()), Boolean.valueOf(textFieldScrollerPosition.m7325f() == Orientation.Vertical));
        }
    }, new Function1<List<? extends Object>, TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextFieldScrollerPosition invoke(List list) {
            Object obj = list.get(1);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Boolean");
            Orientation orientation = ((Boolean) obj).booleanValue() ? Orientation.Vertical : Orientation.Horizontal;
            Object obj2 = list.get(0);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new TextFieldScrollerPosition(orientation, ((Float) obj2).floatValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableFloatState offset;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState maximum;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Rect previousCursorRect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long previousSelection;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState orientation;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m7329a() {
            return TextFieldScrollerPosition.f10453g;
        }
    }

    public TextFieldScrollerPosition(Orientation orientation, float f3) {
        this.offset = PrimitiveSnapshotStateKt.m15370a(f3);
        this.maximum = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.previousCursorRect = Rect.INSTANCE.m17508a();
        this.previousSelection = TextRange.INSTANCE.m22400a();
        this.orientation = SnapshotStateKt.m15826i(orientation, SnapshotStateKt.m15834q());
    }

    public /* synthetic */ TextFieldScrollerPosition(Orientation orientation, float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(orientation, (i3 & 2) != 0 ? 0.0f : f3);
    }

    /* JADX INFO: renamed from: g */
    private final void m7320g(float f3) {
        this.maximum.mo15325o(f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m7321b(float cursorStart, float cursorEnd, int containerSize) {
        float f3;
        float fM7323d = m7323d();
        float f4 = containerSize;
        float f5 = fM7323d + f4;
        if (cursorEnd <= f5 && (cursorStart >= fM7323d || cursorEnd - cursorStart <= f4)) {
            f3 = (cursorStart >= fM7323d || cursorEnd - cursorStart > f4) ? 0.0f : cursorStart - fM7323d;
        } else {
            f3 = cursorEnd - f5;
        }
        m7326h(m7323d() + f3);
    }

    /* JADX INFO: renamed from: c */
    public final float m7322c() {
        return this.maximum.mo15227c();
    }

    /* JADX INFO: renamed from: d */
    public final float m7323d() {
        return this.offset.mo15227c();
    }

    /* JADX INFO: renamed from: e */
    public final int m7324e(long selection) {
        if (TextRange.m22395n(selection) != TextRange.m22395n(this.previousSelection)) {
            return TextRange.m22395n(selection);
        }
        return TextRange.m22390i(selection) != TextRange.m22390i(this.previousSelection) ? TextRange.m22390i(selection) : TextRange.m22393l(selection);
    }

    /* JADX INFO: renamed from: f */
    public final Orientation m7325f() {
        return (Orientation) this.orientation.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m7326h(float f3) {
        this.offset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: i */
    public final void m7327i(long j3) {
        this.previousSelection = j3;
    }

    /* JADX INFO: renamed from: j */
    public final void m7328j(Orientation orientation, Rect cursorRect, int containerSize, int textFieldSize) {
        float f3 = textFieldSize - containerSize;
        m7320g(f3);
        if (cursorRect.m17496o() != this.previousCursorRect.m17496o() || cursorRect.m17499r() != this.previousCursorRect.m17499r()) {
            boolean z2 = orientation == Orientation.Vertical;
            m7321b(z2 ? cursorRect.m17499r() : cursorRect.m17496o(), z2 ? cursorRect.m17490i() : cursorRect.m17497p(), containerSize);
            this.previousCursorRect = cursorRect;
        }
        m7326h(RangesKt.m151911l(m7323d(), 0.0f, f3));
    }
}
