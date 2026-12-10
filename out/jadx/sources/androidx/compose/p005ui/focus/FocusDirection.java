package androidx.compose.p005ui.focus;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusDirection;", "", "", "value", "j", "(I)I", "", C13832nb.f102296q, "(I)Ljava/lang/String;", "m", "other", "", CampaignEx.JSON_KEY_AD_K, "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class FocusDirection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f26245c = m17199j(1);

    /* JADX INFO: renamed from: d */
    private static final int f26246d = m17199j(2);

    /* JADX INFO: renamed from: e */
    private static final int f26247e = m17199j(3);

    /* JADX INFO: renamed from: f */
    private static final int f26248f = m17199j(4);

    /* JADX INFO: renamed from: g */
    private static final int f26249g = m17199j(5);

    /* JADX INFO: renamed from: h */
    private static final int f26250h = m17199j(6);

    /* JADX INFO: renamed from: i */
    private static final int f26251i = m17199j(7);

    /* JADX INFO: renamed from: j */
    private static final int f26252j = m17199j(8);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR&\u0010\u0013\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR&\u0010\u0016\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusDirection$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/focus/FocusDirection;", "Next", "I", "e", "()I", "Previous", "f", "Left", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Right", "g", "Up", "h", "Down", "a", "Enter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEnter-dhqQ-8s$annotations", "Exit", "c", "getExit-dhqQ-8s$annotations", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m17205a() {
            return FocusDirection.f26250h;
        }

        /* JADX INFO: renamed from: b */
        public final int m17206b() {
            return FocusDirection.f26251i;
        }

        /* JADX INFO: renamed from: c */
        public final int m17207c() {
            return FocusDirection.f26252j;
        }

        /* JADX INFO: renamed from: d */
        public final int m17208d() {
            return FocusDirection.f26247e;
        }

        /* JADX INFO: renamed from: e */
        public final int m17209e() {
            return FocusDirection.f26245c;
        }

        /* JADX INFO: renamed from: f */
        public final int m17210f() {
            return FocusDirection.f26246d;
        }

        /* JADX INFO: renamed from: g */
        public final int m17211g() {
            return FocusDirection.f26248f;
        }

        /* JADX INFO: renamed from: h */
        public final int m17212h() {
            return FocusDirection.f26249g;
        }
    }

    private /* synthetic */ FocusDirection(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ FocusDirection m17198i(int i3) {
        return new FocusDirection(i3);
    }

    /* JADX INFO: renamed from: j */
    public static int m17199j(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m17200k(int i3, Object obj) {
        return (obj instanceof FocusDirection) && i3 == ((FocusDirection) obj).getValue();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m17201l(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: m */
    public static int m17202m(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: n */
    public static String m17203n(int i3) {
        if (m17201l(i3, f26245c)) {
            return "Next";
        }
        if (m17201l(i3, f26246d)) {
            return "Previous";
        }
        if (m17201l(i3, f26247e)) {
            return "Left";
        }
        if (m17201l(i3, f26248f)) {
            return "Right";
        }
        if (m17201l(i3, f26249g)) {
            return "Up";
        }
        if (m17201l(i3, f26250h)) {
            return "Down";
        }
        if (m17201l(i3, f26251i)) {
            return "Enter";
        }
        return m17201l(i3, f26252j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return m17200k(this.value, obj);
    }

    public int hashCode() {
        return m17202m(this.value);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m17203n(this.value);
    }
}
