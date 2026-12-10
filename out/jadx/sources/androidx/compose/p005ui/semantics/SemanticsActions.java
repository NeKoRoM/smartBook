package androidx.compose.p005ui.semantics;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R5\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR)\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rRS\u0010\u001e\u001a>\u0012:\u00128\u00124\u00122\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u00160\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rRH\u0010$\u001a3\u0012/\u0012-\b\u0001\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0!\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR/\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\rR2\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR>\u0010/\u001a)\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b.\u0010\rR;\u00102\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t000\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u000b\u001a\u0004\b\u001a\u0010\rR/\u00103\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u001b\u0010\rR/\u00106\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b5\u0010\rR/\u00108\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b7\u0010\rR)\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b:\u0010\rR/\u0010=\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b1\u0010\rR)\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b4\u0010\rR2\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010\u000b\u0012\u0004\bB\u0010\u0003\u001a\u0004\bA\u0010\rR)\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u000b\u001a\u0004\b\u0010\u0010\rR)\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u000b\u001a\u0004\b\u001c\u0010\rR)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\bD\u0010\rR)\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b&\u0010\rR)\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b\n\u0010\rR)\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u000b\u001a\u0004\b\"\u0010\rR)\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\bF\u0010\rR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u0013\u0010\rR)\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u000b\u001a\u0004\b@\u0010\rR)\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b<\u0010\rR)\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u000b\u001a\u0004\b9\u0010\rR)\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u000b\u001a\u0004\b>\u0010\rR5\u0010W\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u000b\u001a\u0004\b*\u0010\r¨\u0006X"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsActions;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/AccessibilityAction;", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "i", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "GetTextLayoutResult", "Lkotlin/Function0;", "c", CampaignEx.JSON_KEY_AD_K, "OnClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "m", "OnLongClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "e", "t", "ScrollBy", "Landroidx/compose/ui/geometry/Offset;", "offset", "Lkotlin/coroutines/Continuation;", "f", "u", "ScrollByOffset", "", "g", "v", "ScrollToIndex", "Landroidx/compose/ui/text/AnnotatedString;", "h", "getOnAutofillText$ui_release", "OnAutofillText", NotificationCompat.CATEGORY_PROGRESS, "w", "SetProgress", "Lkotlin/Function3;", "j", "SetSelection", "SetText", "l", "z", "SetTextSubstitution", "A", "ShowTextSubstitution", C13832nb.f102296q, "a", "ClearTextSubstitution", "o", "InsertTextAtCursor", TtmlNode.TAG_P, "OnImeAction", CampaignEx.JSON_KEY_AD_Q, "getPerformImeAction", "getPerformImeAction$annotations", "PerformImeAction", "r", "CopyText", "s", "CutText", "PasteText", "Expand", "Collapse", "Dismiss", "RequestFocus", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "CustomActions", "PageUp", "PageLeft", "B", "PageDown", "C", "PageRight", "D", "GetScrollViewportLength", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SemanticsActions {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PageLeft;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PageDown;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PageRight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final SemanticsPropertyKey GetScrollViewportLength;

    /* JADX INFO: renamed from: E */
    public static final int f29524E;

    /* JADX INFO: renamed from: a */
    public static final SemanticsActions f29525a = new SemanticsActions();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SemanticsPropertyKey GetTextLayoutResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final SemanticsPropertyKey OnClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final SemanticsPropertyKey OnLongClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ScrollBy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ScrollByOffset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ScrollToIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final SemanticsPropertyKey OnAutofillText;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final SemanticsPropertyKey SetProgress;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final SemanticsPropertyKey SetSelection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final SemanticsPropertyKey SetText;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final SemanticsPropertyKey SetTextSubstitution;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ShowTextSubstitution;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final SemanticsPropertyKey ClearTextSubstitution;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final SemanticsPropertyKey InsertTextAtCursor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final SemanticsPropertyKey OnImeAction;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PerformImeAction;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final SemanticsPropertyKey CopyText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final SemanticsPropertyKey CutText;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PasteText;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Expand;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Collapse;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final SemanticsPropertyKey Dismiss;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final SemanticsPropertyKey RequestFocus;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final SemanticsPropertyKey CustomActions;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final SemanticsPropertyKey PageUp;

    static {
        SemanticsPropertiesKt$ActionPropertyKey$1 semanticsPropertiesKt$ActionPropertyKey$1 = new Function2<AccessibilityAction<Function<? extends Boolean>>, AccessibilityAction<Function<? extends Boolean>>, AccessibilityAction<Function<? extends Boolean>>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AccessibilityAction invoke(AccessibilityAction accessibilityAction, AccessibilityAction accessibilityAction2) {
                String label;
                Function action;
                if (accessibilityAction == null || (label = accessibilityAction.getLabel()) == null) {
                    label = accessibilityAction2.getLabel();
                }
                if (accessibilityAction == null || (action = accessibilityAction.getAction()) == null) {
                    action = accessibilityAction2.getAction();
                }
                return new AccessibilityAction(label, action);
            }
        };
        GetTextLayoutResult = SemanticsPropertiesKt.m21876b("GetTextLayoutResult", semanticsPropertiesKt$ActionPropertyKey$1);
        OnClick = SemanticsPropertiesKt.m21876b("OnClick", semanticsPropertiesKt$ActionPropertyKey$1);
        OnLongClick = SemanticsPropertiesKt.m21876b("OnLongClick", semanticsPropertiesKt$ActionPropertyKey$1);
        ScrollBy = SemanticsPropertiesKt.m21876b("ScrollBy", semanticsPropertiesKt$ActionPropertyKey$1);
        ScrollByOffset = new SemanticsPropertyKey("ScrollByOffset", null, 2, null);
        ScrollToIndex = SemanticsPropertiesKt.m21876b("ScrollToIndex", semanticsPropertiesKt$ActionPropertyKey$1);
        OnAutofillText = SemanticsPropertiesKt.m21876b("OnAutofillText", semanticsPropertiesKt$ActionPropertyKey$1);
        SetProgress = SemanticsPropertiesKt.m21876b("SetProgress", semanticsPropertiesKt$ActionPropertyKey$1);
        SetSelection = SemanticsPropertiesKt.m21876b("SetSelection", semanticsPropertiesKt$ActionPropertyKey$1);
        SetText = SemanticsPropertiesKt.m21876b("SetText", semanticsPropertiesKt$ActionPropertyKey$1);
        SetTextSubstitution = SemanticsPropertiesKt.m21876b("SetTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        ShowTextSubstitution = SemanticsPropertiesKt.m21876b("ShowTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        ClearTextSubstitution = SemanticsPropertiesKt.m21876b("ClearTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        InsertTextAtCursor = SemanticsPropertiesKt.m21876b("InsertTextAtCursor", semanticsPropertiesKt$ActionPropertyKey$1);
        OnImeAction = SemanticsPropertiesKt.m21876b("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$1);
        PerformImeAction = SemanticsPropertiesKt.m21876b("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$1);
        CopyText = SemanticsPropertiesKt.m21876b("CopyText", semanticsPropertiesKt$ActionPropertyKey$1);
        CutText = SemanticsPropertiesKt.m21876b("CutText", semanticsPropertiesKt$ActionPropertyKey$1);
        PasteText = SemanticsPropertiesKt.m21876b("PasteText", semanticsPropertiesKt$ActionPropertyKey$1);
        Expand = SemanticsPropertiesKt.m21876b("Expand", semanticsPropertiesKt$ActionPropertyKey$1);
        Collapse = SemanticsPropertiesKt.m21876b("Collapse", semanticsPropertiesKt$ActionPropertyKey$1);
        Dismiss = SemanticsPropertiesKt.m21876b("Dismiss", semanticsPropertiesKt$ActionPropertyKey$1);
        RequestFocus = SemanticsPropertiesKt.m21876b("RequestFocus", semanticsPropertiesKt$ActionPropertyKey$1);
        CustomActions = SemanticsPropertiesKt.m21874a("CustomActions");
        PageUp = SemanticsPropertiesKt.m21876b("PageUp", semanticsPropertiesKt$ActionPropertyKey$1);
        PageLeft = SemanticsPropertiesKt.m21876b("PageLeft", semanticsPropertiesKt$ActionPropertyKey$1);
        PageDown = SemanticsPropertiesKt.m21876b("PageDown", semanticsPropertiesKt$ActionPropertyKey$1);
        PageRight = SemanticsPropertiesKt.m21876b("PageRight", semanticsPropertiesKt$ActionPropertyKey$1);
        GetScrollViewportLength = SemanticsPropertiesKt.m21876b("GetScrollViewportLength", semanticsPropertiesKt$ActionPropertyKey$1);
        f29524E = 8;
    }

    private SemanticsActions() {
    }

    /* JADX INFO: renamed from: A */
    public final SemanticsPropertyKey m21704A() {
        return ShowTextSubstitution;
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsPropertyKey m21705a() {
        return ClearTextSubstitution;
    }

    /* JADX INFO: renamed from: b */
    public final SemanticsPropertyKey m21706b() {
        return Collapse;
    }

    /* JADX INFO: renamed from: c */
    public final SemanticsPropertyKey m21707c() {
        return CopyText;
    }

    /* JADX INFO: renamed from: d */
    public final SemanticsPropertyKey m21708d() {
        return CustomActions;
    }

    /* JADX INFO: renamed from: e */
    public final SemanticsPropertyKey m21709e() {
        return CutText;
    }

    /* JADX INFO: renamed from: f */
    public final SemanticsPropertyKey m21710f() {
        return Dismiss;
    }

    /* JADX INFO: renamed from: g */
    public final SemanticsPropertyKey m21711g() {
        return Expand;
    }

    /* JADX INFO: renamed from: h */
    public final SemanticsPropertyKey m21712h() {
        return GetScrollViewportLength;
    }

    /* JADX INFO: renamed from: i */
    public final SemanticsPropertyKey m21713i() {
        return GetTextLayoutResult;
    }

    /* JADX INFO: renamed from: j */
    public final SemanticsPropertyKey m21714j() {
        return InsertTextAtCursor;
    }

    /* JADX INFO: renamed from: k */
    public final SemanticsPropertyKey m21715k() {
        return OnClick;
    }

    /* JADX INFO: renamed from: l */
    public final SemanticsPropertyKey m21716l() {
        return OnImeAction;
    }

    /* JADX INFO: renamed from: m */
    public final SemanticsPropertyKey m21717m() {
        return OnLongClick;
    }

    /* JADX INFO: renamed from: n */
    public final SemanticsPropertyKey m21718n() {
        return PageDown;
    }

    /* JADX INFO: renamed from: o */
    public final SemanticsPropertyKey m21719o() {
        return PageLeft;
    }

    /* JADX INFO: renamed from: p */
    public final SemanticsPropertyKey m21720p() {
        return PageRight;
    }

    /* JADX INFO: renamed from: q */
    public final SemanticsPropertyKey m21721q() {
        return PageUp;
    }

    /* JADX INFO: renamed from: r */
    public final SemanticsPropertyKey m21722r() {
        return PasteText;
    }

    /* JADX INFO: renamed from: s */
    public final SemanticsPropertyKey m21723s() {
        return RequestFocus;
    }

    /* JADX INFO: renamed from: t */
    public final SemanticsPropertyKey m21724t() {
        return ScrollBy;
    }

    /* JADX INFO: renamed from: u */
    public final SemanticsPropertyKey m21725u() {
        return ScrollByOffset;
    }

    /* JADX INFO: renamed from: v */
    public final SemanticsPropertyKey m21726v() {
        return ScrollToIndex;
    }

    /* JADX INFO: renamed from: w */
    public final SemanticsPropertyKey m21727w() {
        return SetProgress;
    }

    /* JADX INFO: renamed from: x */
    public final SemanticsPropertyKey m21728x() {
        return SetSelection;
    }

    /* JADX INFO: renamed from: y */
    public final SemanticsPropertyKey m21729y() {
        return SetText;
    }

    /* JADX INFO: renamed from: z */
    public final SemanticsPropertyKey m21730z() {
        return SetTextSubstitution;
    }
}
