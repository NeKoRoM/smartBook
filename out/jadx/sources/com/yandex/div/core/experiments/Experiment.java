package com.yandex.div.core.experiments;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/experiments/Experiment;", "", "", C14170v8.h.f104159W, "", "defaultValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "c", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class Experiment {

    /* JADX INFO: renamed from: f */
    public static final Experiment f132001f;

    /* JADX INFO: renamed from: g */
    public static final Experiment f132002g;

    /* JADX INFO: renamed from: h */
    public static final Experiment f132003h;

    /* JADX INFO: renamed from: i */
    public static final Experiment f132004i;

    /* JADX INFO: renamed from: j */
    public static final Experiment f132005j;

    /* JADX INFO: renamed from: m */
    public static final Experiment f132008m;

    /* JADX INFO: renamed from: n */
    public static final Experiment f132009n;

    /* JADX INFO: renamed from: q */
    public static final Experiment f132012q;

    /* JADX INFO: renamed from: r */
    public static final Experiment f132013r;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean defaultValue;

    /* JADX INFO: renamed from: d */
    public static final Experiment f132000d = new Experiment("TAP_BEACONS_ENABLED", 0, "tap_beacons_enabled", false, 2, null);

    /* JADX INFO: renamed from: k */
    public static final Experiment f132006k = new Experiment("ACCESSIBILITY_ENABLED", 6, "accessibility_enabled", true);

    /* JADX INFO: renamed from: l */
    public static final Experiment f132007l = new Experiment("VIEW_POOL_ENABLED", 7, "view_pool_enabled", true);

    /* JADX INFO: renamed from: o */
    public static final Experiment f132010o = new Experiment("RESOURCE_CACHE_ENABLED", 10, "resource_cache_enabled", true);

    /* JADX INFO: renamed from: p */
    public static final Experiment f132011p = new Experiment("SHOW_RENDERING_TIME", 11, "demo_activity_rendering_time_enabled", false);

    /* JADX INFO: renamed from: s */
    public static final Experiment f132014s = new Experiment("COMPLEX_REBIND_ENABLED", 14, "complex_rebind_enabled", false, 2, null);

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ Experiment[] f132015t = m120352a();

    static {
        int i3 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        f132001f = new Experiment("VISIBILITY_BEACONS_ENABLED", 1, "visibility_beacons_enabled", z2, i3, defaultConstructorMarker);
        int i4 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z3 = false;
        f132002g = new Experiment("LONGTAP_ACTIONS_PASS_TO_CHILD_ENABLED", 2, "longtap_actions_pass_to_child", z3, i4, defaultConstructorMarker2);
        f132003h = new Experiment("IGNORE_ACTION_MENU_ITEMS_ENABLED", 3, "override_context_menu_handler", z2, i3, defaultConstructorMarker);
        f132004i = new Experiment("HYPHENATION_SUPPORT_ENABLED", 4, "support_hyphenation", z3, i4, defaultConstructorMarker2);
        f132005j = new Experiment("VISUAL_ERRORS_ENABLED", 5, "visual_errors", z2, i3, defaultConstructorMarker);
        int i5 = 2;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        boolean z4 = false;
        f132008m = new Experiment("VIEW_POOL_PROFILING_ENABLED", 8, "view_pool_profiling_enabled", z4, i5, defaultConstructorMarker3);
        int i6 = 2;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        boolean z5 = false;
        f132009n = new Experiment("VIEW_POOL_OPTIMIZATION_DEBUG", 9, "view_pool_optimization_debug", z5, i6, defaultConstructorMarker4);
        f132012q = new Experiment("MULTIPLE_STATE_CHANGE_ENABLED", 12, "multiple_state_change_enabled", z4, i5, defaultConstructorMarker3);
        f132013r = new Experiment("BIND_ON_ATTACH_ENABLED", 13, "bind_on_attach_enabled", z5, i6, defaultConstructorMarker4);
    }

    private Experiment(String str, int i3, String str2, boolean z2) {
        super(str, i3);
        this.key = str2;
        this.defaultValue = z2;
    }

    /* synthetic */ Experiment(String str, int i3, String str2, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, str2, (i4 & 2) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ Experiment[] m120352a() {
        return new Experiment[]{f132000d, f132001f, f132002g, f132003h, f132004i, f132005j, f132006k, f132007l, f132008m, f132009n, f132010o, f132011p, f132012q, f132013r, f132014s};
    }

    public static Experiment valueOf(String str) {
        return (Experiment) Enum.valueOf(Experiment.class, str);
    }

    public static Experiment[] values() {
        return (Experiment[]) f132015t.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDefaultValue() {
        return this.defaultValue;
    }
}
