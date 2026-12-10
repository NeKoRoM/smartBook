package androidx.compose.p005ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.collection.ArraySet;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.AbstractC1643d;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.platform.AndroidComposeView;
import androidx.compose.p005ui.platform.SemanticsNodeCopy;
import androidx.compose.p005ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.p005ui.platform.SemanticsUtils_androidKt;
import androidx.compose.p005ui.platform.coreshims.AutofillIdCompat;
import androidx.compose.p005ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.p005ui.platform.coreshims.ViewCompatShims;
import androidx.compose.p005ui.platform.coreshims.ViewStructureCompat;
import androidx.compose.p005ui.semantics.AccessibilityAction;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsActions;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import androidx.compose.p005ui.semantics.SemanticsPropertyKey;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.util.ListUtilsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.util.LongSparseArrayKt;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13371cr;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0095\u0001\u0096\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u001fJ\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00100J\u0017\u00102\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u0010\u001fJ\u000f\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u0010\u001fJ\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\u001fJ\u0017\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b?\u0010>J\u0010\u0010@\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000fH\u0000¢\u0006\u0004\bB\u0010\u001fJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\bC\u0010#J\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010\u001fJ\u000f\u0010E\u001a\u00020\u000fH\u0000¢\u0006\u0004\bE\u0010\u001fJ\u000f\u0010F\u001a\u00020\u000fH\u0000¢\u0006\u0004\bF\u0010\u001fJ/\u00107\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0KH\u0001¢\u0006\u0004\b7\u0010NJ'\u0010S\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u00002\u000e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0PH\u0001¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR*\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010d\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b)\u0010^\u0012\u0004\bc\u0010\u001f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020$0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020 0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u000f0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u001d\u0010\u0082\u0001\u001a\u00020~8\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\bW\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R,\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b4\u0010\u0083\u0001\u001a\u0005\b{\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010\u0017R\u0018\u0010\u0088\u0001\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u00102R\u001e\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\r0e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010fR\u0018\u0010\u008c\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010tR\u0017\u0010\u0091\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010\u0090\u0001R\u001e\u0010\u0094\u0001\u001a\u00020r8@X\u0080\u0004¢\u0006\u000f\u0012\u0005\b\u0093\u0001\u0010\u001f\u001a\u0006\b\u0087\u0001\u0010\u0092\u0001¨\u0006\u0097\u0001"}, m150671d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "Landroidx/compose/ui/contentcapture/ContentCaptureManager;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function0;", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "onContentCaptureSession", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/semantics/SemanticsNode;", "newNode", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "oldNode", "", "D", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/platform/SemanticsNodeCopy;)V", "B", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "newSemanticsNodes", "f", "(Landroidx/collection/IntObjectMap;)V", "", "id", "", "newText", "C", "(ILjava/lang/String;)V", "I", "()V", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "t", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/platform/coreshims/ViewStructureCompat;", "F", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/compose/ui/platform/coreshims/ViewStructureCompat;", "virtualId", "viewStructure", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroidx/compose/ui/platform/coreshims/ViewStructureCompat;)V", "e", "(I)V", "s", "node", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/ui/semantics/SemanticsNode;)V", "H", "J", "E", C13832nb.f102296q, "h", "Landroid/view/View;", "v", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/LifecycleOwner;", "owner", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/lifecycle/LifecycleOwner;)V", "K", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "x", "z", "w", "u", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "([J[ILjava/util/function/Consumer;)V", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", C13371cr.f99728n, "A", "(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;Landroid/util/LongSparseArray;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/platform/AndroidComposeView;", "m", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function0;", "getOnContentCaptureSession", "()Lkotlin/jvm/functions/Function0;", "setOnContentCaptureSession", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "getContentCaptureSession$ui_release", "()Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "setContentCaptureSession$ui_release", "(Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;)V", "getContentCaptureSession$ui_release$annotations", "contentCaptureSession", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntObjectMap;", "bufferedAppearedNodes", "Landroidx/collection/MutableIntSet;", "g", "Landroidx/collection/MutableIntSet;", "bufferedDisappearedNodes", "", "SendRecurringContentCaptureEventsIntervalMillis", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "i", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "translateStatus", "", "j", "Z", "currentSemanticsNodesInvalidated", "Landroidx/collection/ArraySet;", CampaignEx.JSON_KEY_AD_K, "Landroidx/collection/ArraySet;", "subtreeChangedLayoutNodes", "Lkotlinx/coroutines/channels/Channel;", "l", "Lkotlinx/coroutines/channels/Channel;", "boundsUpdateChannel", "Landroid/os/Handler;", "Landroid/os/Handler;", "getHandler$ui_release", "()Landroid/os/Handler;", "handler", "Landroidx/collection/IntObjectMap;", "()Landroidx/collection/IntObjectMap;", "setCurrentSemanticsNodes$ui_release", "currentSemanticsNodes", "o", "currentSemanticsNodesSnapshotTimestampMillis", TtmlNode.TAG_P, "previousSemanticsNodes", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "previousSemanticsRoot", "r", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "contentCaptureChangeChecker", "()Z", "isEnabled$ui_release$annotations", "isEnabled", "TranslateStatus", "ViewTranslationHelperMethods", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidContentCaptureManager implements ContentCaptureManager, DefaultLifecycleObserver, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidComposeView view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function0 onContentCaptureSession;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ContentCaptureSessionCompat contentCaptureSession;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private long currentSemanticsNodesSnapshotTimestampMillis;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private SemanticsNodeCopy previousSemanticsRoot;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableIntObjectMap bufferedAppearedNodes = new MutableIntObjectMap(0, 1, null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableIntSet bufferedDisappearedNodes = new MutableIntSet(0, 1, null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long SendRecurringContentCaptureEventsIntervalMillis = 100;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private TranslateStatus translateStatus = TranslateStatus.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated = true;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ArraySet subtreeChangedLayoutNodes = new ArraySet(0, 1, null);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Channel boundsUpdateChannel = ChannelKt.m158891b(1, null, null, 6, null);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private IntObjectMap currentSemanticsNodes = IntObjectMapKt.m2285b();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private MutableIntObjectMap previousSemanticsNodes = IntObjectMapKt.m2286c();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Runnable contentCaptureChangeChecker = new Runnable() { // from class: androidx.compose.ui.contentcapture.a
        @Override // java.lang.Runnable
        public final void run() {
            AndroidContentCaptureManager.m17040k(this.f26150b);
        }
    };

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private enum TranslateStatus {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods;", "", "<init>", "()V", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", C13371cr.f99728n, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;Landroid/util/LongSparseArray;)V", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "c", "(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;[J[ILjava/util/function/Consumer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @RequiresApi
    @SourceDebugExtension
    static final class ViewTranslationHelperMethods {

        /* JADX INFO: renamed from: a */
        public static final ViewTranslationHelperMethods f26141a = new ViewTranslationHelperMethods();

        private ViewTranslationHelperMethods() {
        }

        /* JADX INFO: renamed from: b */
        private final void m17063b(AndroidContentCaptureManager contentCaptureManager, LongSparseArray response) {
            TranslationResponseValue value;
            CharSequence text;
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
            SemanticsNode semanticsNodeM21389b;
            AccessibilityAction accessibilityAction;
            Function1 function1;
            LongIterator longIteratorM27651a = LongSparseArrayKt.m27651a(response);
            while (longIteratorM27651a.hasNext()) {
                long jMo2342a = longIteratorM27651a.mo2342a();
                ViewTranslationResponse viewTranslationResponseM17075a = AbstractC1446i.m17075a(response.get(jMo2342a));
                if (viewTranslationResponseM17075a != null && (value = viewTranslationResponseM17075a.getValue("android:text")) != null && (text = value.getText()) != null && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) contentCaptureManager.m17049l().m2279c((int) jMo2342a)) != null && (semanticsNodeM21389b = semanticsNodeWithAdjustedBounds.getSemanticsNode()) != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNodeM21389b.getUnmergedConfig(), SemanticsActions.f29525a.m21730z())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m17064e(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray longSparseArray) {
            f26141a.m17063b(androidContentCaptureManager, longSparseArray);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0073  */
        @DoNotInline
        @RequiresApi
        /* JADX INFO: renamed from: c */
        public final void m17065c(@NotNull AndroidContentCaptureManager contentCaptureManager, @NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
            SemanticsNode semanticsNodeM21389b;
            String strM23729e;
            for (long j3 : virtualIds) {
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) contentCaptureManager.m17049l().m2279c((int) j3);
                if (semanticsNodeWithAdjustedBounds != null && (semanticsNodeM21389b = semanticsNodeWithAdjustedBounds.getSemanticsNode()) != null) {
                    AbstractC1445h.m17074a();
                    ViewTranslationRequest.Builder builderM17073a = AbstractC1444g.m17073a(contentCaptureManager.getView().getAutofillId(), semanticsNodeM21389b.getId());
                    List list = (List) SemanticsConfigurationKt.m21744a(semanticsNodeM21389b.getUnmergedConfig(), SemanticsProperties.f29582a.m21797D());
                    if (list != null && (strM23729e = ListUtilsKt.m23729e(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderM17073a.setValue("android:text", TranslationRequestValue.forText(new AnnotatedString(strM23729e, null, null, 6, null)));
                        requestsCollector.accept(builderM17073a.build());
                    }
                }
            }
        }

        @DoNotInline
        @RequiresApi
        /* JADX INFO: renamed from: d */
        public final void m17066d(@NotNull final AndroidContentCaptureManager contentCaptureManager, @NotNull final LongSparseArray<ViewTranslationResponse> response) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.m151739e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                m17063b(contentCaptureManager, response);
            } else {
                contentCaptureManager.getView().post(new Runnable() { // from class: androidx.compose.ui.contentcapture.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidContentCaptureManager.ViewTranslationHelperMethods.m17064e(contentCaptureManager, response);
                    }
                });
            }
        }
    }

    public AndroidContentCaptureManager(AndroidComposeView androidComposeView, Function0 function0) {
        this.view = androidComposeView;
        this.onContentCaptureSession = function0;
        this.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().m21793a(), IntObjectMapKt.m2285b());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[LOOP:1: B:13:0x0042->B:25:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[EDGE_INSN: B:44:0x0084->B:26:0x0084 BREAK  A[LOOP:1: B:13:0x0042->B:25:0x0081], SYNTHETIC] */
    /* JADX INFO: renamed from: B */
    private final void m17026B(SemanticsNode newNode, SemanticsNodeCopy oldNode) {
        List listM21773t = newNode.m21773t();
        int size = listM21773t.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM21773t.get(i3);
            if (m17049l().m2277a(semanticsNode.getId()) && !oldNode.getChildren().m2289a(semanticsNode.getId())) {
                m17031G(semanticsNode);
            }
        }
        MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
        int[] iArr = mutableIntObjectMap.keys;
        long[] jArr = mutableIntObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            int i7 = iArr[(i4 << 3) + i6];
                            if (!m17049l().m2277a(i7)) {
                                m17037e(i7);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        List listM21773t2 = newNode.m21773t();
        int size2 = listM21773t2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) listM21773t2.get(i8);
            if (m17049l().m2277a(semanticsNode2.getId()) && this.previousSemanticsNodes.m2277a(semanticsNode2.getId())) {
                Object objM2279c = this.previousSemanticsNodes.m2279c(semanticsNode2.getId());
                if (objM2279c == null) {
                    InlineClassHelperKt.m19570c("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                m17026B(semanticsNode2, (SemanticsNodeCopy) objM2279c);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private final void m17027C(int id, String newText) {
        ContentCaptureSessionCompat contentCaptureSessionCompat;
        if (Build.VERSION.SDK_INT >= 29 && (contentCaptureSessionCompat = this.contentCaptureSession) != null) {
            AutofillId autofillIdM21509a = contentCaptureSessionCompat.m21509a(id);
            if (autofillIdM21509a != null) {
                contentCaptureSessionCompat.m21511c(autofillIdM21509a, newText);
            } else {
                InlineClassHelperKt.m19570c("Invalid content capture ID");
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[LOOP:1: B:15:0x0057->B:28:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EDGE_INSN: B:46:0x009a->B:29:0x009a BREAK  A[LOOP:1: B:15:0x0057->B:28:0x0097], SYNTHETIC] */
    /* JADX INFO: renamed from: D */
    private final void m17028D(SemanticsNode newNode, SemanticsNodeCopy oldNode) {
        MutableIntSet mutableIntSet = new MutableIntSet(0, 1, null);
        List listM21773t = newNode.m21773t();
        int size = listM21773t.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM21773t.get(i3);
            if (m17049l().m2277a(semanticsNode.getId())) {
                if (!oldNode.getChildren().m2289a(semanticsNode.getId())) {
                    m17043t(newNode.getLayoutNode());
                    return;
                }
                mutableIntSet.m2411f(semanticsNode.getId());
            }
        }
        MutableIntSet mutableIntSetM21386a = oldNode.getChildren();
        int[] iArr = mutableIntSetM21386a.elements;
        long[] jArr = mutableIntSetM21386a.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128 && !mutableIntSet.m2289a(iArr[(i4 << 3) + i6])) {
                            m17043t(newNode.getLayoutNode());
                            return;
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        List listM21773t2 = newNode.m21773t();
        int size2 = listM21773t2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) listM21773t2.get(i7);
            if (m17049l().m2277a(semanticsNode2.getId())) {
                Object objM2279c = this.previousSemanticsNodes.m2279c(semanticsNode2.getId());
                if (objM2279c == null) {
                    InlineClassHelperKt.m19570c("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                m17028D(semanticsNode2, (SemanticsNodeCopy) objM2279c);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private final void m17029E() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        IntObjectMap intObjectMapM17049l = m17049l();
        Object[] objArr = intObjectMapM17049l.values;
        long[] jArr = intObjectMapM17049l.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        SemanticsConfiguration semanticsConfigurationM21776w = ((SemanticsNodeWithAdjustedBounds) objArr[(i3 << 3) + i5]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsProperties.f29582a.m21820r()), Boolean.FALSE) && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsActions.f29525a.m21704A())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private final ViewStructureCompat m17030F(SemanticsNode semanticsNode) {
        AutofillIdCompat autofillIdCompatM21522a;
        AutofillId autofillIdM21507a;
        String strM21397h;
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.contentCaptureSession;
        if (contentCaptureSessionCompat == null || Build.VERSION.SDK_INT < 29 || (autofillIdCompatM21522a = ViewCompatShims.m21522a(this.view)) == null) {
            return null;
        }
        SemanticsNode semanticsNodeM21771r = semanticsNode.m21771r();
        if (semanticsNodeM21771r != null) {
            autofillIdM21507a = contentCaptureSessionCompat.m21509a(semanticsNodeM21771r.getId());
            if (autofillIdM21507a == null) {
                return null;
            }
        } else {
            autofillIdM21507a = autofillIdCompatM21522a.m21507a();
        }
        ViewStructureCompat viewStructureCompatM21510b = contentCaptureSessionCompat.m21510b(autofillIdM21507a, semanticsNode.getId());
        if (viewStructureCompatM21510b == null) {
            return null;
        }
        SemanticsConfiguration semanticsConfigurationM21776w = semanticsNode.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (semanticsConfigurationM21776w.m21733d(semanticsProperties.m21825w())) {
            return null;
        }
        Bundle bundleM21529a = viewStructureCompatM21510b.m21529a();
        if (bundleM21529a != null) {
            bundleM21529a.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
        }
        String str = (String) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, semanticsProperties.m21796C());
        if (str != null) {
            viewStructureCompatM21510b.m21533e(semanticsNode.getId(), null, null, str);
        }
        List list = (List) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, semanticsProperties.m21797D());
        if (list != null) {
            viewStructureCompatM21510b.m21530b("android.widget.TextView");
            viewStructureCompatM21510b.m21534f(ListUtilsKt.m23729e(list, "\n", null, null, 0, null, null, 62, null));
        }
        AnnotatedString annotatedString = (AnnotatedString) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, semanticsProperties.m21809g());
        if (annotatedString != null) {
            viewStructureCompatM21510b.m21530b("android.widget.EditText");
            viewStructureCompatM21510b.m21534f(annotatedString);
        }
        List list2 = (List) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, semanticsProperties.m21806d());
        if (list2 != null) {
            viewStructureCompatM21510b.m21531c(ListUtilsKt.m23729e(list2, "\n", null, null, 0, null, null, 62, null));
        }
        Role role = (Role) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, semanticsProperties.m21827y());
        if (role != null && (strM21397h = SemanticsUtils_androidKt.m21397h(role.getValue())) != null) {
            viewStructureCompatM21510b.m21530b(strM21397h);
        }
        TextLayoutResult textLayoutResultM21394e = SemanticsUtils_androidKt.m21394e(semanticsConfigurationM21776w);
        if (textLayoutResultM21394e != null) {
            TextLayoutInput layoutInput = textLayoutResultM21394e.getLayoutInput();
            viewStructureCompatM21510b.m21535g(TextUnit.m23657h(layoutInput.getStyle().m22431l()) * layoutInput.getDensity().getDensity() * layoutInput.getDensity().getFontScale(), 0, 0, 0);
        }
        Rect rectM21762h = semanticsNode.m21762h();
        viewStructureCompatM21510b.m21532d((int) rectM21762h.m17496o(), (int) rectM21762h.m17499r(), 0, 0, (int) rectM21762h.m17503v(), (int) rectM21762h.m17495n());
        return viewStructureCompatM21510b;
    }

    /* JADX INFO: renamed from: G */
    private final void m17031G(SemanticsNode node) {
        if (m17051o()) {
            m17034J(node);
            m17036d(node.getId(), m17030F(node));
            List listM21773t = node.m21773t();
            int size = listM21773t.size();
            for (int i3 = 0; i3 < size; i3++) {
                m17031G((SemanticsNode) listM21773t.get(i3));
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m17032H(SemanticsNode node) {
        if (m17051o()) {
            m17037e(node.getId());
            List listM21773t = node.m21773t();
            int size = listM21773t.size();
            for (int i3 = 0; i3 < size; i3++) {
                m17032H((SemanticsNode) listM21773t.get(i3));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    /* JADX INFO: renamed from: I */
    private final void m17033I() {
        this.previousSemanticsNodes.m2397i();
        IntObjectMap intObjectMapM17049l = m17049l();
        int[] iArr = intObjectMapM17049l.keys;
        Object[] objArr = intObjectMapM17049l.values;
        long[] jArr = intObjectMapM17049l.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            this.previousSemanticsNodes.m2401t(iArr[i6], new SemanticsNodeCopy(((SemanticsNodeWithAdjustedBounds) objArr[i6]).getSemanticsNode(), m17049l()));
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        this.previousSemanticsRoot = new SemanticsNodeCopy(this.view.getSemanticsOwner().m21793a(), m17049l());
    }

    /* JADX INFO: renamed from: J */
    private final void m17034J(SemanticsNode node) {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        Function1 function2;
        SemanticsConfiguration semanticsConfigurationM21776w = node.getUnmergedConfig();
        Boolean bool = (Boolean) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsProperties.f29582a.m21820r());
        if (this.translateStatus == TranslateStatus.SHOW_ORIGINAL && Intrinsics.m151739e(bool, Boolean.TRUE)) {
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsActions.f29525a.m21704A());
            if (accessibilityAction2 == null || (function2 = (Function1) accessibilityAction2.getAction()) == null) {
                return;
            }
            return;
        }
        if (this.translateStatus != TranslateStatus.SHOW_TRANSLATED || !Intrinsics.m151739e(bool, Boolean.FALSE) || (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsActions.f29525a.m21704A())) == null || (function1 = (Function1) accessibilityAction.getAction()) == null) {
            return;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m17036d(int virtualId, ViewStructureCompat viewStructure) {
        if (viewStructure == null) {
            return;
        }
        if (this.bufferedDisappearedNodes.m2289a(virtualId)) {
            this.bufferedDisappearedNodes.m2415q(virtualId);
        } else {
            this.bufferedAppearedNodes.m2401t(virtualId, viewStructure);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m17037e(int virtualId) {
        if (this.bufferedAppearedNodes.m2278b(virtualId)) {
            this.bufferedAppearedNodes.m2399q(virtualId);
        } else {
            this.bufferedDisappearedNodes.m2411f(virtualId);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m17038f(IntObjectMap newSemanticsNodes) {
        int[] iArr = newSemanticsNodes.keys;
        long[] jArr = newSemanticsNodes.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        int i6 = iArr[(i3 << 3) + i5];
                        SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) this.previousSemanticsNodes.m2279c(i6);
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) newSemanticsNodes.m2279c(i6);
                        SemanticsNode semanticsNodeM21389b = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getSemanticsNode() : null;
                        if (semanticsNodeM21389b == null) {
                            InlineClassHelperKt.m19570c("no value for specified key");
                            throw new KotlinNothingValueException();
                        }
                        if (semanticsNodeCopy == null) {
                            Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it = semanticsNodeM21389b.getUnmergedConfig().iterator();
                            while (it.hasNext()) {
                                SemanticsPropertyKey<?> key = it.next().getKey();
                                SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
                                if (Intrinsics.m151739e(key, semanticsProperties.m21797D())) {
                                    List list = (List) SemanticsConfigurationKt.m21744a(semanticsNodeM21389b.getUnmergedConfig(), semanticsProperties.m21797D());
                                    m17027C(semanticsNodeM21389b.getId(), String.valueOf(list != null ? (AnnotatedString) CollectionsKt.m151152w0(list) : null));
                                }
                            }
                        } else {
                            Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it2 = semanticsNodeM21389b.getUnmergedConfig().iterator();
                            while (it2.hasNext()) {
                                SemanticsPropertyKey<?> key2 = it2.next().getKey();
                                SemanticsProperties semanticsProperties2 = SemanticsProperties.f29582a;
                                if (Intrinsics.m151739e(key2, semanticsProperties2.m21797D())) {
                                    List list2 = (List) SemanticsConfigurationKt.m21744a(semanticsNodeCopy.getUnmergedConfig(), semanticsProperties2.m21797D());
                                    AnnotatedString annotatedString = list2 != null ? (AnnotatedString) CollectionsKt.m151152w0(list2) : null;
                                    List list3 = (List) SemanticsConfigurationKt.m21744a(semanticsNodeM21389b.getUnmergedConfig(), semanticsProperties2.m21797D());
                                    AnnotatedString annotatedString2 = list3 != null ? (AnnotatedString) CollectionsKt.m151152w0(list3) : null;
                                    if (!Intrinsics.m151739e(annotatedString, annotatedString2)) {
                                        m17027C(semanticsNodeM21389b.getId(), String.valueOf(annotatedString2));
                                    }
                                }
                            }
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m17039h() {
        AccessibilityAction accessibilityAction;
        Function0 function0;
        IntObjectMap intObjectMapM17049l = m17049l();
        Object[] objArr = intObjectMapM17049l.values;
        long[] jArr = intObjectMapM17049l.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        SemanticsConfiguration semanticsConfigurationM21776w = ((SemanticsNodeWithAdjustedBounds) objArr[(i3 << 3) + i5]).getSemanticsNode().getUnmergedConfig();
                        if (SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsProperties.f29582a.m21820r()) != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsActions.f29525a.m21705a())) != null && (function0 = (Function0) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m17040k(AndroidContentCaptureManager androidContentCaptureManager) {
        if (androidContentCaptureManager.m17051o()) {
            AbstractC1643d.m20759c(androidContentCaptureManager.view, false, 1, null);
            androidContentCaptureManager.m17028D(androidContentCaptureManager.view.getSemanticsOwner().m21793a(), androidContentCaptureManager.previousSemanticsRoot);
            androidContentCaptureManager.m17026B(androidContentCaptureManager.view.getSemanticsOwner().m21793a(), androidContentCaptureManager.previousSemanticsRoot);
            androidContentCaptureManager.m17038f(androidContentCaptureManager.m17049l());
            androidContentCaptureManager.m17033I();
            androidContentCaptureManager.checkingForSemanticsChanges = false;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m17041n() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        IntObjectMap intObjectMapM17049l = m17049l();
        Object[] objArr = intObjectMapM17049l.values;
        long[] jArr = intObjectMapM17049l.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        SemanticsConfiguration semanticsConfigurationM21776w = ((SemanticsNodeWithAdjustedBounds) objArr[(i3 << 3) + i5]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsProperties.f29582a.m21820r()), Boolean.TRUE) && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21776w, SemanticsActions.f29525a.m21704A())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[LOOP:0: B:13:0x0031->B:23:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x006d A[EDGE_INSN: B:53:0x006d->B:24:0x006d BREAK  A[LOOP:0: B:13:0x0031->B:23:0x0066], SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    private final void m17042s() {
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.contentCaptureSession;
        if (contentCaptureSessionCompat != null && Build.VERSION.SDK_INT >= 29) {
            long j3 = 255;
            char c3 = 7;
            if (this.bufferedAppearedNodes.m2283g()) {
                ArrayList arrayList = new ArrayList();
                MutableIntObjectMap mutableIntObjectMap = this.bufferedAppearedNodes;
                Object[] objArr = mutableIntObjectMap.values;
                long[] jArr = mutableIntObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j4 = jArr[i3];
                        long[] jArr2 = jArr;
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((j4 & j3) < 128) {
                                    arrayList.add((ViewStructureCompat) objArr[(i3 << 3) + i5]);
                                }
                                j4 >>= 8;
                                i5++;
                                j3 = 255;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                            jArr = jArr2;
                            j3 = 255;
                        } else if (i3 != length) {
                            break;
                            break;
                        } else {
                            i3++;
                            jArr = jArr2;
                            j3 = 255;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(((ViewStructureCompat) arrayList.get(i6)).m21536h());
                }
                contentCaptureSessionCompat.m21512d(arrayList2);
                this.bufferedAppearedNodes.m2397i();
            }
            if (this.bufferedDisappearedNodes.m2291c()) {
                ArrayList arrayList3 = new ArrayList();
                MutableIntSet mutableIntSet = this.bufferedDisappearedNodes;
                int[] iArr = mutableIntSet.elements;
                long[] jArr3 = mutableIntSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j5 = jArr3[i7];
                        if ((((~j5) << c3) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8 - ((~(i7 - length2)) >>> 31);
                            for (int i9 = 0; i9 < i8; i9++) {
                                if ((j5 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i7 << 3) + i9]));
                                }
                                j5 >>= 8;
                            }
                            if (i8 != 8) {
                                break;
                            }
                        }
                        if (i7 == length2) {
                            break;
                        }
                        i7++;
                        c3 = 7;
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i10)).intValue()));
                }
                contentCaptureSessionCompat.m21513e(CollectionsKt.m151139p1(arrayList4));
                this.bufferedDisappearedNodes.m2412h();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m17043t(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo147629A(Unit.f175455a);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m17044A(AndroidContentCaptureManager contentCaptureManager, LongSparseArray response) {
        ViewTranslationHelperMethods.f26141a.m17066d(contentCaptureManager, response);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public void mo17045K(LifecycleOwner owner) {
        m17032H(this.view.getSemanticsOwner().m21793a());
        m17042s();
        this.contentCaptureSession = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:14:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m17046c(kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = (androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1) r0
            int r1 = r0.f26146p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26146p = r1
            goto L18
        L13:
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f26144n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f26146p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r2 = r0.f26143m
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.f26142l
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r5 = (androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager) r5
            kotlin.ResultKt.m150695b(r10)     // Catch: java.lang.Throwable -> L35
        L33:
            r10 = r2
            goto L56
        L35:
            r10 = move-exception
            goto La5
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L40:
            java.lang.Object r2 = r0.f26143m
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.f26142l
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r5 = (androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager) r5
            kotlin.ResultKt.m150695b(r10)     // Catch: java.lang.Throwable -> L35
            goto L66
        L4c:
            kotlin.ResultKt.m150695b(r10)
            kotlinx.coroutines.channels.Channel r10 = r9.boundsUpdateChannel     // Catch: java.lang.Throwable -> La3
            kotlinx.coroutines.channels.ChannelIterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> La3
            r5 = r9
        L56:
            r0.f26142l = r5     // Catch: java.lang.Throwable -> L35
            r0.f26143m = r10     // Catch: java.lang.Throwable -> L35
            r0.f26146p = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.mo158840a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L63
            return r1
        L63:
            r8 = r2
            r2 = r10
            r10 = r8
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L9b
            r2.next()     // Catch: java.lang.Throwable -> L35
            boolean r10 = r5.m17051o()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L7a
            r5.m17042s()     // Catch: java.lang.Throwable -> L35
        L7a:
            boolean r10 = r5.checkingForSemanticsChanges     // Catch: java.lang.Throwable -> L35
            if (r10 != 0) goto L87
            r5.checkingForSemanticsChanges = r4     // Catch: java.lang.Throwable -> L35
            android.os.Handler r10 = r5.handler     // Catch: java.lang.Throwable -> L35
            java.lang.Runnable r6 = r5.contentCaptureChangeChecker     // Catch: java.lang.Throwable -> L35
            r10.post(r6)     // Catch: java.lang.Throwable -> L35
        L87:
            androidx.collection.ArraySet r10 = r5.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L35
            r10.clear()     // Catch: java.lang.Throwable -> L35
            long r6 = r5.SendRecurringContentCaptureEventsIntervalMillis     // Catch: java.lang.Throwable -> L35
            r0.f26142l = r5     // Catch: java.lang.Throwable -> L35
            r0.f26143m = r2     // Catch: java.lang.Throwable -> L35
            r0.f26146p = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m158438b(r6, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L33
            return r1
        L9b:
            androidx.collection.ArraySet r10 = r5.subtreeChangedLayoutNodes
            r10.clear()
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        La3:
            r10 = move-exception
            r5 = r9
        La5:
            androidx.collection.ArraySet r0 = r5.subtreeChangedLayoutNodes
            r0.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager.m17046c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31502d(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31501c(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: l */
    public final IntObjectMap m17049l() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = SemanticsUtils_androidKt.m21391b(this.view.getSemanticsOwner());
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m17051o() {
        return ContentCaptureManager.INSTANCE.m17067a() && this.contentCaptureSession != null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v2) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v2) {
        this.handler.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31500b(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: q */
    public void mo17053q(LifecycleOwner owner) {
        this.contentCaptureSession = (ContentCaptureSessionCompat) this.onContentCaptureSession.invoke();
        m17031G(this.view.getSemanticsOwner().m21793a());
        m17042s();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31499a(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: u */
    public final void m17055u() {
        this.translateStatus = TranslateStatus.SHOW_ORIGINAL;
        m17039h();
    }

    /* JADX INFO: renamed from: v */
    public final void m17056v(long[] virtualIds, int[] supportedFormats, Consumer requestsCollector) {
        ViewTranslationHelperMethods.f26141a.m17065c(this, virtualIds, supportedFormats, requestsCollector);
    }

    /* JADX INFO: renamed from: w */
    public final void m17057w() {
        this.translateStatus = TranslateStatus.SHOW_ORIGINAL;
        m17041n();
    }

    /* JADX INFO: renamed from: x */
    public final void m17058x(LayoutNode layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (m17051o()) {
            m17043t(layoutNode);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m17059y() {
        this.currentSemanticsNodesInvalidated = true;
        if (!m17051o() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.contentCaptureChangeChecker);
    }

    /* JADX INFO: renamed from: z */
    public final void m17060z() {
        this.translateStatus = TranslateStatus.SHOW_TRANSLATED;
        m17029E();
    }
}
