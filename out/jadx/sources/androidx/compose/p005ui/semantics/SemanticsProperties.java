package androidx.compose.p005ui.semantics;

import androidx.compose.p005ui.autofill.ContentDataType;
import androidx.compose.p005ui.autofill.ContentType;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b&\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b \u0010\nR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\b\u001a\u0004\b,\u0010\nR&\u00100\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010\b\u0012\u0004\b/\u0010\u0003\u001a\u0004\b.\u0010\nR \u00103\u001a\b\u0012\u0004\u0012\u0002010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010\b\u001a\u0004\b\u0012\u0010\nR \u00106\u001a\b\u0012\u0004\u0012\u0002040\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002070\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\b\u001a\u0004\b9\u0010\nR\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020;0\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\b\u001a\u0004\b%\u0010\nR\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020;0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b>\u0010\nR\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\b8\u0010\nR\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\b\u001a\u0004\b2\u0010\nR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\bD\u0010\nR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\b\u001a\u0004\bG\u0010\nR#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\bJ\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020I0\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\b\u001a\u0004\bL\u0010\nR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b<\u0010\nR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020I0\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\bR\u0010\nR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\b\u001a\u0004\bO\u0010\nR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020W0\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\b\u001a\u0004\bX\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\b\u001a\u0004\bF\u0010\nR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bX\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020]0\\0\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\b\u001a\u0004\b+\u0010\nR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\b\u001a\u0004\b5\u0010\nR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\u00048\u0006¢\u0006\f\n\u0004\b`\u0010\b\u001a\u0004\bA\u0010\n¨\u0006b"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsProperties;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "ContentDescription", "c", "B", "StateDescription", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "x", "ProgressBarRangeInfo", "e", "v", "PaneTitle", "", "f", "z", "SelectableGroup", "Landroidx/compose/ui/semantics/CollectionInfo;", "g", "a", "CollectionInfo", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "h", "CollectionItemInfo", "i", "j", "Heading", "Disabled", "Landroidx/compose/ui/semantics/LiveRegionMode;", CampaignEx.JSON_KEY_AD_K, "t", "LiveRegion", "", "l", "Focused", "m", "s", "IsTraversalGroup", C13832nb.f102296q, "getInvisibleToUser$annotations", "InvisibleToUser", "Landroidx/compose/ui/autofill/ContentType;", "o", "ContentType", "Landroidx/compose/ui/autofill/ContentDataType;", TtmlNode.TAG_P, "ContentDataType", "", CampaignEx.JSON_KEY_AD_Q, "H", "TraversalIndex", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "r", "HorizontalScrollAxisRange", "I", "VerticalScrollAxisRange", "IsPopup", "u", "IsDialog", "Landroidx/compose/ui/semantics/Role;", "y", "Role", "w", "C", "TestTag", "Landroidx/compose/ui/text/AnnotatedString;", "D", "Text", "F", "TextSubstitution", "IsShowingTextSubstitution", "A", "EditableText", "Landroidx/compose/ui/text/TextRange;", "E", "TextSelectionRange", "Landroidx/compose/ui/text/input/ImeAction;", "ImeAction", "Selected", "Landroidx/compose/ui/state/ToggleableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ToggleableState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "J", "MaxTextLength", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SemanticsProperties {

    /* JADX INFO: renamed from: a */
    public static final SemanticsProperties f29582a = new SemanticsProperties();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ContentDescription = SemanticsPropertiesKt.m21876b("ContentDescription", new Function2<List<? extends String>, List<? extends String>, List<? extends String>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(List list, List list2) {
            List listR1;
            if (list == null || (listR1 = CollectionsKt.m151143r1(list)) == null) {
                return list2;
            }
            listR1.addAll(list2);
            return listR1;
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final SemanticsPropertyKey StateDescription = SemanticsPropertiesKt.m21874a("StateDescription");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ProgressBarRangeInfo = SemanticsPropertiesKt.m21874a("ProgressBarRangeInfo");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PaneTitle = SemanticsPropertiesKt.m21876b("PaneTitle", new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final SemanticsPropertyKey SelectableGroup = SemanticsPropertiesKt.m21874a("SelectableGroup");

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final SemanticsPropertyKey CollectionInfo = SemanticsPropertiesKt.m21874a("CollectionInfo");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final SemanticsPropertyKey CollectionItemInfo = SemanticsPropertiesKt.m21874a("CollectionItemInfo");

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Heading = SemanticsPropertiesKt.m21874a("Heading");

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Disabled = SemanticsPropertiesKt.m21874a("Disabled");

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final SemanticsPropertyKey LiveRegion = SemanticsPropertiesKt.m21874a("LiveRegion");

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Focused = SemanticsPropertiesKt.m21874a("Focused");

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IsTraversalGroup = SemanticsPropertiesKt.m21874a("IsTraversalGroup");

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final SemanticsPropertyKey InvisibleToUser = new SemanticsPropertyKey("InvisibleToUser", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ContentType = new SemanticsPropertyKey("ContentType", new Function2<ContentType, ContentType, ContentType>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentType$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ContentType invoke(ContentType contentType, ContentType contentType2) {
            return contentType;
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ContentDataType = new SemanticsPropertyKey("ContentDataType", new Function2<ContentDataType, ContentDataType, ContentDataType>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDataType$1
        /* JADX INFO: renamed from: b */
        public final ContentDataType m21829b(ContentDataType contentDataType, int i3) {
            return contentDataType;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21829b((ContentDataType) obj, ((ContentDataType) obj2).getDataType());
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final SemanticsPropertyKey TraversalIndex = SemanticsPropertiesKt.m21876b("TraversalIndex", new Function2<Float, Float, Float>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1
        /* JADX INFO: renamed from: b */
        public final Float m21839b(Float f3, float f4) {
            return f3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21839b((Float) obj, ((Number) obj2).floatValue());
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final SemanticsPropertyKey HorizontalScrollAxisRange = SemanticsPropertiesKt.m21874a("HorizontalScrollAxisRange");

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final SemanticsPropertyKey VerticalScrollAxisRange = SemanticsPropertiesKt.m21874a("VerticalScrollAxisRange");

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IsPopup = SemanticsPropertiesKt.m21876b("IsPopup", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IsDialog = SemanticsPropertiesKt.m21876b("IsDialog", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Role = SemanticsPropertiesKt.m21876b("Role", new Function2<Role, Role, Role>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
        /* JADX INFO: renamed from: b */
        public final Role m21836b(Role role, int i3) {
            return role;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21836b((Role) obj, ((Role) obj2).getValue());
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final SemanticsPropertyKey TestTag = new SemanticsPropertyKey("TestTag", false, new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            return str;
        }
    });

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Text = SemanticsPropertiesKt.m21876b("Text", new Function2<List<? extends AnnotatedString>, List<? extends AnnotatedString>, List<? extends AnnotatedString>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(List list, List list2) {
            List listR1;
            if (list == null || (listR1 = CollectionsKt.m151143r1(list)) == null) {
                return list2;
            }
            listR1.addAll(list2);
            return listR1;
        }
    });

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final SemanticsPropertyKey TextSubstitution = new SemanticsPropertyKey("TextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IsShowingTextSubstitution = new SemanticsPropertyKey("IsShowingTextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final SemanticsPropertyKey EditableText = SemanticsPropertiesKt.m21874a("EditableText");

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final SemanticsPropertyKey TextSelectionRange = SemanticsPropertiesKt.m21874a("TextSelectionRange");

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ImeAction = SemanticsPropertiesKt.m21874a("ImeAction");

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Selected = SemanticsPropertiesKt.m21874a("Selected");

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ToggleableState = SemanticsPropertiesKt.m21874a("ToggleableState");

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Password = SemanticsPropertiesKt.m21874a("Password");

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Error = SemanticsPropertiesKt.m21874a("Error");

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IndexForKey = new SemanticsPropertyKey("IndexForKey", null, 2, null);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final SemanticsPropertyKey IsEditable = new SemanticsPropertyKey("IsEditable", null, 2, null);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final SemanticsPropertyKey MaxTextLength = new SemanticsPropertyKey("MaxTextLength", null, 2, null);

    /* JADX INFO: renamed from: K */
    public static final int f29581K = 8;

    private SemanticsProperties() {
    }

    /* JADX INFO: renamed from: A */
    public final SemanticsPropertyKey m21794A() {
        return Selected;
    }

    /* JADX INFO: renamed from: B */
    public final SemanticsPropertyKey m21795B() {
        return StateDescription;
    }

    /* JADX INFO: renamed from: C */
    public final SemanticsPropertyKey m21796C() {
        return TestTag;
    }

    /* JADX INFO: renamed from: D */
    public final SemanticsPropertyKey m21797D() {
        return Text;
    }

    /* JADX INFO: renamed from: E */
    public final SemanticsPropertyKey m21798E() {
        return TextSelectionRange;
    }

    /* JADX INFO: renamed from: F */
    public final SemanticsPropertyKey m21799F() {
        return TextSubstitution;
    }

    /* JADX INFO: renamed from: G */
    public final SemanticsPropertyKey m21800G() {
        return ToggleableState;
    }

    /* JADX INFO: renamed from: H */
    public final SemanticsPropertyKey m21801H() {
        return TraversalIndex;
    }

    /* JADX INFO: renamed from: I */
    public final SemanticsPropertyKey m21802I() {
        return VerticalScrollAxisRange;
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsPropertyKey m21803a() {
        return CollectionInfo;
    }

    /* JADX INFO: renamed from: b */
    public final SemanticsPropertyKey m21804b() {
        return CollectionItemInfo;
    }

    /* JADX INFO: renamed from: c */
    public final SemanticsPropertyKey m21805c() {
        return ContentDataType;
    }

    /* JADX INFO: renamed from: d */
    public final SemanticsPropertyKey m21806d() {
        return ContentDescription;
    }

    /* JADX INFO: renamed from: e */
    public final SemanticsPropertyKey m21807e() {
        return ContentType;
    }

    /* JADX INFO: renamed from: f */
    public final SemanticsPropertyKey m21808f() {
        return Disabled;
    }

    /* JADX INFO: renamed from: g */
    public final SemanticsPropertyKey m21809g() {
        return EditableText;
    }

    /* JADX INFO: renamed from: h */
    public final SemanticsPropertyKey m21810h() {
        return Error;
    }

    /* JADX INFO: renamed from: i */
    public final SemanticsPropertyKey m21811i() {
        return Focused;
    }

    /* JADX INFO: renamed from: j */
    public final SemanticsPropertyKey m21812j() {
        return Heading;
    }

    /* JADX INFO: renamed from: k */
    public final SemanticsPropertyKey m21813k() {
        return HorizontalScrollAxisRange;
    }

    /* JADX INFO: renamed from: l */
    public final SemanticsPropertyKey m21814l() {
        return ImeAction;
    }

    /* JADX INFO: renamed from: m */
    public final SemanticsPropertyKey m21815m() {
        return IndexForKey;
    }

    /* JADX INFO: renamed from: n */
    public final SemanticsPropertyKey m21816n() {
        return InvisibleToUser;
    }

    /* JADX INFO: renamed from: o */
    public final SemanticsPropertyKey m21817o() {
        return IsDialog;
    }

    /* JADX INFO: renamed from: p */
    public final SemanticsPropertyKey m21818p() {
        return IsEditable;
    }

    /* JADX INFO: renamed from: q */
    public final SemanticsPropertyKey m21819q() {
        return IsPopup;
    }

    /* JADX INFO: renamed from: r */
    public final SemanticsPropertyKey m21820r() {
        return IsShowingTextSubstitution;
    }

    /* JADX INFO: renamed from: s */
    public final SemanticsPropertyKey m21821s() {
        return IsTraversalGroup;
    }

    /* JADX INFO: renamed from: t */
    public final SemanticsPropertyKey m21822t() {
        return LiveRegion;
    }

    /* JADX INFO: renamed from: u */
    public final SemanticsPropertyKey m21823u() {
        return MaxTextLength;
    }

    /* JADX INFO: renamed from: v */
    public final SemanticsPropertyKey m21824v() {
        return PaneTitle;
    }

    /* JADX INFO: renamed from: w */
    public final SemanticsPropertyKey m21825w() {
        return Password;
    }

    /* JADX INFO: renamed from: x */
    public final SemanticsPropertyKey m21826x() {
        return ProgressBarRangeInfo;
    }

    /* JADX INFO: renamed from: y */
    public final SemanticsPropertyKey m21827y() {
        return Role;
    }

    /* JADX INFO: renamed from: z */
    public final SemanticsPropertyKey m21828z() {
        return SelectableGroup;
    }
}
