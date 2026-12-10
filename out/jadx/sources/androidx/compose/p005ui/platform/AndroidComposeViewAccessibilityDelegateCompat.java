package androidx.compose.p005ui.platform;

import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.collection.ArraySet;
import androidx.collection.IntList;
import androidx.collection.IntListKt;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.SparseArrayCompat;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.R;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.AbstractC1643d;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.HitTestResult;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.platform.accessibility.CollectionInfo_androidKt;
import androidx.compose.p005ui.semantics.AccessibilityAction;
import androidx.compose.p005ui.semantics.CustomAccessibilityAction;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.ScrollAxisRange;
import androidx.compose.p005ui.semantics.SemanticsActions;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsNodeKt;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import androidx.compose.p005ui.semantics.SemanticsPropertiesAndroid;
import androidx.compose.p005ui.semantics.SemanticsPropertyKey;
import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.platform.AndroidAccessibilitySpannableString_androidKt;
import androidx.compose.p005ui.text.platform.URLSpanCache;
import androidx.compose.p005ui.util.ListUtilsKt;
import androidx.compose.p005ui.viewinterop.AndroidViewHolder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0010Å\u0002Æ\u0002Ç\u0002È\u0002É\u0002Ê\u0002Ë\u0002Ì\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\u0019\u001a\u00020\t2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\u0014\b\u0002\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"JC\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001f0\u001eH\u0002¢\u0006\u0004\b'\u0010(J+\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\u0019\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001fH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001062\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b9\u00108J\u001f\u0010:\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u00105J\u0017\u0010;\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b;\u0010/J\u001f\u0010<\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u00105J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u0004\u0018\u00010@*\u00020=H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\bC\u00105J\u0017\u0010D\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010EJ=\u0010K\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020M2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000bH\u0003¢\u0006\u0004\bQ\u0010RJ?\u0010X\u001a\u00020M2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u000b2\b\u0010U\u001a\u0004\u0018\u00010\u000b2\b\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bZ\u0010EJ)\u0010^\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u000b2\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b^\u0010_J1\u0010a\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00122\u0006\u0010`\u001a\u0002062\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010g\u001a\u0004\u0018\u00010f2\b\u0010c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bi\u0010jJ/\u0010l\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u00109*\u00020V2\b\u0010W\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010k\u001a\u00020\u000bH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020&2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020&2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\br\u0010qJ\u001f\u0010u\u001a\u00020&2\u0006\u0010o\u001a\u00020n2\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020&H\u0002¢\u0006\u0004\bw\u0010-J\u000f\u0010x\u001a\u00020&H\u0002¢\u0006\u0004\bx\u0010-J\u001d\u0010z\u001a\u00020&2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bz\u0010{J&\u0010\u007f\u001a\u00020\t2\u0006\u0010|\u001a\u00020\u000b2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020}0IH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020&2\u0007\u0010\u0081\u0001\u001a\u00020}H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J.\u0010\u0086\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b2\t\u0010\u0085\u0001\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J%\u0010\u008b\u0001\u001a\u00020&2\u0007\u0010\u0088\u0001\u001a\u00020\u001b2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008d\u0001\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J5\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001b2\u0007\u0010\u008f\u0001\u001a\u00020\u000b2\u0007\u0010\u0090\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001a\u0010\u0094\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0094\u0001\u0010jJ5\u0010\u0098\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001b2\u0007\u0010\u0095\u0001\u001a\u00020\u000b2\u0007\u0010\u0096\u0001\u001a\u00020\u000b2\u0007\u0010\u0097\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001a\u0010\u009a\u0001\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009b\u0001J\u0019\u0010\u009d\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0005\b\u009d\u0001\u0010/J(\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u008f\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001d\u0010¡\u0001\u001a\u0004\u0018\u0001062\b\u0010\u0015\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0005\b¡\u0001\u00108J\u0019\u0010£\u0001\u001a\u0004\u0018\u00010=*\u00030¢\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J-\u0010¥\u0001\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001b\u0010¨\u0001\u001a\u00020\t2\u0007\u0010N\u001a\u00030§\u0001H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J&\u0010\u00ad\u0001\u001a\u00020\u000b2\b\u0010«\u0001\u001a\u00030ª\u00012\b\u0010¬\u0001\u001a\u00030ª\u0001H\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001d\u0010²\u0001\u001a\u00030±\u00012\b\u0010°\u0001\u001a\u00030¯\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0011\u0010´\u0001\u001a\u00020&H\u0000¢\u0006\u0005\b´\u0001\u0010-J\u0013\u0010µ\u0001\u001a\u00020&H\u0080@¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0019\u0010·\u0001\u001a\u00020&2\u0006\u0010o\u001a\u00020nH\u0000¢\u0006\u0005\b·\u0001\u0010qR\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R/\u0010Â\u0001\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\b¼\u0001\u0010½\u0001\u0012\u0005\bÁ\u0001\u0010-\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010jR=\u0010Ë\u0001\u001a\u000f\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\t0Ã\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÄ\u0001\u0010Å\u0001\u0012\u0005\bÊ\u0001\u0010-\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R2\u0010Ö\u0001\u001a\u00020\t2\u0007\u0010Ð\u0001\u001a\u00020\t8\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010\u009a\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R*\u0010Þ\u0001\u001a\u00030×\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0018\u0010æ\u0001\u001a\u00030ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001RD\u0010ë\u0001\u001a-\u0012\u000f\u0012\r è\u0001*\u0005\u0018\u00010ç\u00010ç\u0001 è\u0001*\u0015\u0012\u000f\u0012\r è\u0001*\u0005\u0018\u00010ç\u00010ç\u0001\u0018\u00010I0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010ï\u0001\u001a\u00030ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u001e\u0010ó\u0001\u001a\u00070ð\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0019\u0010õ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010½\u0001R\u001b\u0010ø\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0019\u0010ú\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010\u009a\u0001R\u001e\u0010þ\u0001\u001a\t\u0012\u0005\u0012\u00030û\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001e\u0010\u0080\u0002\u001a\t\u0012\u0005\u0012\u00030û\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010ý\u0001R'\u0010\u0084\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020V0\u0081\u00020\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R'\u0010\u0087\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020V0\u0085\u00020\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0083\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010½\u0001R\u001b\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001e\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u00020n0\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010\u008e\u0002R\u001e\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020&0\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u0091\u0002R\u0019\u0010\u0094\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u009a\u0001R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0095\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010\u009a\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0019\u0010\u009f\u0002\u001a\u00020s8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R*\u0010§\u0002\u001a\u00030 \u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R*\u0010«\u0002\u001a\u00030 \u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010¢\u0002\u001a\u0006\b©\u0002\u0010¤\u0002\"\u0006\bª\u0002\u0010¦\u0002R\u001f\u0010°\u0002\u001a\u0002068\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¬\u0002\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002R\u001f\u0010³\u0002\u001a\u0002068\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0002\u0010\u00ad\u0002\u001a\u0006\b²\u0002\u0010¯\u0002R\u0018\u0010·\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R \u0010¸\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010ý\u0001R\u001a\u0010º\u0002\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010¹\u0002R\u0018\u0010»\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u009a\u0001R\u0017\u0010¾\u0002\u001a\u00030¼\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010½\u0002R\u001d\u0010¿\u0002\u001a\b\u0012\u0004\u0012\u00020}0\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010ê\u0001R$\u0010À\u0002\u001a\u000f\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020&0Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010Å\u0001R\u0017\u0010Â\u0002\u001a\u00020\t8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010Ó\u0001R\u0017\u0010Ä\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÃ\u0002\u0010Ó\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Í\u0002"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/core/view/AccessibilityDelegateCompat;", "Landroidx/compose/ui/platform/AndroidComposeView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "currentSemanticsNodes", "", "vertical", "", "direction", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "O", "(Landroidx/collection/IntObjectMap;ZIJ)Z", "virtualViewId", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "S", "(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "node", "Landroid/graphics/Rect;", "L", "(Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;)Landroid/graphics/Rect;", "layoutIsRtl", "Ljava/util/ArrayList;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/collections/ArrayList;", "parentListToSort", "Landroidx/collection/MutableIntObjectMap;", "", "containerChildrenMapping", "W0", "(ZLjava/util/ArrayList;Landroidx/collection/MutableIntObjectMap;)Ljava/util/List;", "currNode", "geometryList", "containerMapToChildren", "", "X", "(Landroidx/compose/ui/semantics/SemanticsNode;Ljava/util/ArrayList;Landroidx/collection/MutableIntObjectMap;)V", "listToSort", "Z0", "(ZLjava/util/List;)Ljava/util/List;", "V0", "()V", "q0", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "info", "semanticsNode", "y0", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "Q0", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "", "g0", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "T0", "f0", "R0", "Landroidx/compose/ui/text/AnnotatedString;", "h0", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/compose/ui/text/AnnotatedString;", "Landroid/text/SpannableString;", "b1", "(Landroidx/compose/ui/text/AnnotatedString;)Landroid/text/SpannableString;", "U0", "n0", "(I)Z", "C0", "eventType", "contentChangeType", "", "contentDescription", "I0", "(IILjava/lang/Integer;Ljava/util/List;)Z", "Landroid/view/accessibility/AccessibilityEvent;", NotificationCompat.CATEGORY_EVENT, "H0", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "R", "(II)Landroid/view/accessibility/AccessibilityEvent;", "fromIndex", "toIndex", "itemCount", "", "text", "U", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "Q", "action", "Landroid/os/Bundle;", "arguments", "v0", "(IILandroid/os/Bundle;)Z", "extraDataKey", "K", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Ljava/lang/String;Landroid/os/Bundle;)V", "textNode", "Landroidx/compose/ui/geometry/Rect;", "bounds", "Landroid/graphics/RectF;", "a1", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/RectF;", "f1", "(I)V", "size", "e1", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "s0", "(Landroidx/compose/ui/node/LayoutNode;)V", "O0", "Landroidx/collection/MutableIntSet;", "subtreeChangedSemanticsNodesIds", "N0", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/collection/MutableIntSet;)V", "P", "g1", "newSemanticsNodes", "M0", "(Landroidx/collection/IntObjectMap;)V", "id", "Landroidx/compose/ui/platform/ScrollObservationScope;", "oldScrollObservationScopes", "B0", "(ILjava/util/List;)Z", "scrollObservationScope", "D0", "(Landroidx/compose/ui/platform/ScrollObservationScope;)V", "semanticsNodeId", "title", "K0", "(IILjava/lang/String;)V", "newNode", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "oldNode", "G0", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/platform/SemanticsNodeCopy;)V", "F0", "(I)I", "granularity", ToolBar.FORWARD, "extendSelection", "d1", "(Landroidx/compose/ui/semantics/SemanticsNode;IZZ)Z", "L0", "start", TtmlNode.END, "traversalMode", "P0", "(Landroidx/compose/ui/semantics/SemanticsNode;IIZ)Z", "Z", "(Landroidx/compose/ui/semantics/SemanticsNode;)I", "Y", "o0", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "j0", "(Landroidx/compose/ui/semantics/SemanticsNode;I)Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "i0", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "k0", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Landroidx/compose/ui/text/AnnotatedString;", "N", "(ZIJ)Z", "Landroid/view/MotionEvent;", "V", "(Landroid/view/MotionEvent;)Z", "", "x", "y", "m0", "(FF)I", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "u0", "M", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/platform/AndroidComposeView;", "l0", "()Landroidx/compose/ui/platform/AndroidComposeView;", "e", "I", "getHoveredVirtualViewId$ui_release", "()I", "setHoveredVirtualViewId$ui_release", "getHoveredVirtualViewId$ui_release$annotations", "hoveredVirtualViewId", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "getOnSendAccessibilityEvent$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnSendAccessibilityEvent$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "getOnSendAccessibilityEvent$ui_release$annotations", "onSendAccessibilityEvent", "Landroid/view/accessibility/AccessibilityManager;", "g", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "value", "h", "getAccessibilityForceEnabledForTesting$ui_release", "()Z", "setAccessibilityForceEnabledForTesting$ui_release", "(Z)V", "accessibilityForceEnabledForTesting", "", "i", "J", "getSendRecurringAccessibilityEventsIntervalMillis$ui_release", "()J", "S0", "(J)V", "SendRecurringAccessibilityEventsIntervalMillis", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "j", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "enabledStateListener", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", CampaignEx.JSON_KEY_AD_K, "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "touchExplorationStateListener", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "kotlin.jvm.PlatformType", "l", "Ljava/util/List;", "enabledServices", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "handler", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", C13832nb.f102296q, "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "nodeProvider", "o", "focusedVirtualViewId", TtmlNode.TAG_P, "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "currentlyFocusedANI", CampaignEx.JSON_KEY_AD_Q, "sendingFocusAffectingEvent", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "r", "Landroidx/collection/MutableIntObjectMap;", "pendingHorizontalScrollEvents", "s", "pendingVerticalScrollEvents", "Landroidx/collection/SparseArrayCompat;", "t", "Landroidx/collection/SparseArrayCompat;", "actionIdToLabel", "Landroidx/collection/MutableObjectIntMap;", "u", "labelToActionId", "v", "accessibilityCursorPosition", "w", "Ljava/lang/Integer;", "previousTraversedNode", "Landroidx/collection/ArraySet;", "Landroidx/collection/ArraySet;", "subtreeChangedLayoutNodes", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "boundsUpdateChannel", "z", "currentSemanticsNodesInvalidated", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "A", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "pendingTextTraversedEvent", "B", "Landroidx/collection/IntObjectMap;", "a0", "()Landroidx/collection/IntObjectMap;", "C", "Landroidx/collection/MutableIntSet;", "paneDisplayed", "Landroidx/collection/MutableIntIntMap;", "D", "Landroidx/collection/MutableIntIntMap;", "e0", "()Landroidx/collection/MutableIntIntMap;", "setIdToBeforeMap$ui_release", "(Landroidx/collection/MutableIntIntMap;)V", "idToBeforeMap", "E", "d0", "setIdToAfterMap$ui_release", "idToAfterMap", "F", "Ljava/lang/String;", "c0", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "b0", "ExtraDataTestTraversalAfterVal", "Landroidx/compose/ui/text/platform/URLSpanCache;", "H", "Landroidx/compose/ui/text/platform/URLSpanCache;", "urlSpanCache", "previousSemanticsNodes", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "previousSemanticsRoot", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "semanticsChangeChecker", "scrollObservationScopes", "scheduleScrollEventIfNeededLambda", "r0", "isTouchExplorationEnabled", "p0", "isEnabled", "Api24Impl", "Api29Impl", "Companion", "ComposeAccessibilityNodeProvider", "LtrBoundsComparator", "PendingTextTraversedEvent", "RtlBoundsComparator", "TopBottomBoundsComparator", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: P */
    public static final int f28820P = 8;

    /* JADX INFO: renamed from: Q */
    private static final IntList f28821Q = IntListKt.m2270b(R.id.f25967a, R.id.f25968b, R.id.f25979m, R.id.f25990x, R.id.f25955A, R.id.f25956B, R.id.f25957C, R.id.f25958D, R.id.f25959E, R.id.f25960F, R.id.f25969c, R.id.f25970d, R.id.f25971e, R.id.f25972f, R.id.f25973g, R.id.f25974h, R.id.f25975i, R.id.f25976j, R.id.f25977k, R.id.f25978l, R.id.f25980n, R.id.f25981o, R.id.f25982p, R.id.f25983q, R.id.f25984r, R.id.f25985s, R.id.f25986t, R.id.f25987u, R.id.f25988v, R.id.f25989w, R.id.f25991y, R.id.f25992z);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private PendingTextTraversedEvent pendingTextTraversedEvent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private IntObjectMap currentSemanticsNodes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private MutableIntSet paneDisplayed;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private MutableIntIntMap idToBeforeMap;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private MutableIntIntMap idToAfterMap;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalBeforeVal;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalAfterVal;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final URLSpanCache urlSpanCache;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private MutableIntObjectMap previousSemanticsNodes;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private SemanticsNodeCopy previousSemanticsRoot;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final Runnable semanticsChangeChecker;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List scrollObservationScopes;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final Function1 scheduleScrollEventIfNeededLambda;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AndroidComposeView view;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int hoveredVirtualViewId = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function1 onSendAccessibilityEvent = new Function1<AccessibilityEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(this.f28880g.getView().getParent().requestSendAccessibilityEvent(this.f28880g.getView(), accessibilityEvent));
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AccessibilityManager accessibilityManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean accessibilityForceEnabledForTesting;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private long SendRecurringAccessibilityEventsIntervalMillis;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final AccessibilityManager.AccessibilityStateChangeListener enabledStateListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private List enabledServices;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ComposeAccessibilityNodeProvider nodeProvider;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int focusedVirtualViewId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private AccessibilityNodeInfoCompat currentlyFocusedANI;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean sendingFocusAffectingEvent;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableIntObjectMap pendingHorizontalScrollEvents;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableIntObjectMap pendingVerticalScrollEvents;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private SparseArrayCompat actionIdToLabel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private SparseArrayCompat labelToActionId;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int accessibilityCursorPosition;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Integer previousTraversedNode;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ArraySet subtreeChangedLayoutNodes;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Channel boundsUpdateChannel;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api24Impl;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Api24Impl {

        /* JADX INFO: renamed from: a */
        public static final Api24Impl f28860a = new Api24Impl();

        private Api24Impl() {
        }

        @JvmStatic
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static final void m21015a(@NotNull AccessibilityNodeInfoCompat info, @NotNull SemanticsNode semanticsNode) {
            AccessibilityAction accessibilityAction;
            if (!AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode) || (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), SemanticsActions.f29525a.m21727w())) == null) {
                return;
            }
            info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionSetProgress, accessibilityAction.getLabel()));
        }
    }

    @RequiresApi
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api29Impl;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Api29Impl {

        /* JADX INFO: renamed from: a */
        public static final Api29Impl f28861a = new Api29Impl();

        private Api29Impl() {
        }

        @JvmStatic
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static final void m21016a(@NotNull AccessibilityNodeInfoCompat info, @NotNull SemanticsNode semanticsNode) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
                SemanticsConfiguration unmergedConfig = semanticsNode.getUnmergedConfig();
                SemanticsActions semanticsActions = SemanticsActions.f29525a;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(unmergedConfig, semanticsActions.m21721q());
                if (accessibilityAction != null) {
                    info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageUp, accessibilityAction.getLabel()));
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21718n());
                if (accessibilityAction2 != null) {
                    info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageDown, accessibilityAction2.getLabel()));
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21719o());
                if (accessibilityAction3 != null) {
                    info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageLeft, accessibilityAction3.getLabel()));
                }
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21720p());
                if (accessibilityAction4 != null) {
                    info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageRight, accessibilityAction4.getLabel()));
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;)V", "", "virtualViewId", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "action", "Landroid/os/Bundle;", "arguments", "", "f", "(IILandroid/os/Bundle;)Z", "info", "", "extraDataKey", "", "a", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Ljava/lang/String;Landroid/os/Bundle;)V", "focus", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class ComposeAccessibilityNodeProvider extends AccessibilityNodeProviderCompat {
        public ComposeAccessibilityNodeProvider() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: a */
        public void mo21017a(int virtualViewId, AccessibilityNodeInfoCompat info, String extraDataKey, Bundle arguments) {
            AndroidComposeViewAccessibilityDelegateCompat.this.m20936K(virtualViewId, info, extraDataKey, arguments);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: b */
        public AccessibilityNodeInfoCompat mo21018b(int virtualViewId) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM20950S = AndroidComposeViewAccessibilityDelegateCompat.this.m20950S(virtualViewId);
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent && virtualViewId == androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId) {
                androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI = accessibilityNodeInfoCompatM20950S;
            }
            return accessibilityNodeInfoCompatM20950S;
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: d */
        public AccessibilityNodeInfoCompat mo21019d(int focus) {
            return mo21018b(AndroidComposeViewAccessibilityDelegateCompat.this.focusedVirtualViewId);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: f */
        public boolean mo21020f(int virtualViewId, int action, Bundle arguments) {
            return AndroidComposeViewAccessibilityDelegateCompat.this.m20992v0(virtualViewId, action, arguments);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsNode;)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class LtrBoundsComparator implements Comparator<SemanticsNode> {

        /* JADX INFO: renamed from: b */
        public static final LtrBoundsComparator f28863b = new LtrBoundsComparator();

        private LtrBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SemanticsNode a3, SemanticsNode b3) {
            Rect rectM21764j = a3.m21764j();
            Rect rectM21764j2 = b3.m21764j();
            int iCompare = Float.compare(rectM21764j.m17496o(), rectM21764j2.m17496o());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectM21764j.m17499r(), rectM21764j2.m17499r());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectM21764j.m17490i(), rectM21764j2.m17490i());
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectM21764j.m17497p(), rectM21764j2.m17497p());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "node", "", "action", "granularity", "fromIndex", "toIndex", "", "traverseTime", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;IIIIJ)V", "a", "Landroidx/compose/ui/semantics/SemanticsNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/semantics/SemanticsNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "e", "f", "J", "()J", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class PendingTextTraversedEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SemanticsNode node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int action;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int granularity;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int fromIndex;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int toIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final long traverseTime;

        public PendingTextTraversedEvent(SemanticsNode semanticsNode, int i3, int i4, int i5, int i6, long j3) {
            this.node = semanticsNode;
            this.action = i3;
            this.granularity = i4;
            this.fromIndex = i5;
            this.toIndex = i6;
            this.traverseTime = j3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFromIndex() {
            return this.fromIndex;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getGranularity() {
            return this.granularity;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SemanticsNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getToIndex() {
            return this.toIndex;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getTraverseTime() {
            return this.traverseTime;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsNode;)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class RtlBoundsComparator implements Comparator<SemanticsNode> {

        /* JADX INFO: renamed from: b */
        public static final RtlBoundsComparator f28870b = new RtlBoundsComparator();

        private RtlBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SemanticsNode a3, SemanticsNode b3) {
            Rect rectM21764j = a3.m21764j();
            Rect rectM21764j2 = b3.m21764j();
            int iCompare = Float.compare(rectM21764j2.m17497p(), rectM21764j.m17497p());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectM21764j.m17499r(), rectM21764j2.m17499r());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectM21764j.m17490i(), rectM21764j2.m17490i());
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectM21764j2.m17496o(), rectM21764j.m17496o());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u000026\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002`\u0006B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJC\u0010\t\u001a\u00020\u000b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator;", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Landroidx/compose/ui/geometry/Rect;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "(Lkotlin/Pair;Lkotlin/Pair;)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class TopBottomBoundsComparator implements Comparator<Pair<? extends Rect, ? extends List<SemanticsNode>>> {

        /* JADX INFO: renamed from: b */
        public static final TopBottomBoundsComparator f28871b = new TopBottomBoundsComparator();

        private TopBottomBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair a3, Pair b3) {
            int iCompare = Float.compare(((Rect) a3.m150681e()).m17499r(), ((Rect) b3.m150681e()).m17499r());
            return iCompare != 0 ? iCompare : Float.compare(((Rect) a3.m150681e()).m17490i(), ((Rect) b3.m150681e()).m17490i());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28872a;

        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[ToggleableState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleableState.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleableState.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28872a = iArr;
        }
    }

    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.accessibilityManager = accessibilityManager;
        this.SendRecurringAccessibilityEventsIntervalMillis = 100L;
        this.enabledStateListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.h
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z2) {
                AndroidComposeViewAccessibilityDelegateCompat.m20956W(this.f29424b, z2);
            }
        };
        this.touchExplorationStateListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.i
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                AndroidComposeViewAccessibilityDelegateCompat.m20967c1(this.f29425a, z2);
            }
        };
        this.enabledServices = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.handler = new Handler(Looper.getMainLooper());
        this.nodeProvider = new ComposeAccessibilityNodeProvider();
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new MutableIntObjectMap(0, 1, null);
        this.pendingVerticalScrollEvents = new MutableIntObjectMap(0, 1, null);
        this.actionIdToLabel = new SparseArrayCompat(0, 1, null);
        this.labelToActionId = new SparseArrayCompat(0, 1, null);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new ArraySet(0, 1, null);
        this.boundsUpdateChannel = ChannelKt.m158891b(1, null, null, 6, null);
        this.currentSemanticsNodesInvalidated = true;
        this.currentSemanticsNodes = IntObjectMapKt.m2285b();
        this.paneDisplayed = new MutableIntSet(0, 1, null);
        this.idToBeforeMap = new MutableIntIntMap(0, 1, null);
        this.idToAfterMap = new MutableIntIntMap(0, 1, null);
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new URLSpanCache();
        this.previousSemanticsNodes = IntObjectMapKt.m2286c();
        this.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().m21793a(), IntObjectMapKt.m2285b());
        androidComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.accessibilityManager;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                accessibilityManager2.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.enabledStateListener);
                accessibilityManager2.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.touchExplorationStateListener);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                AndroidComposeViewAccessibilityDelegateCompat.this.handler.removeCallbacks(AndroidComposeViewAccessibilityDelegateCompat.this.semanticsChangeChecker);
                AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.accessibilityManager;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                accessibilityManager2.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.enabledStateListener);
                accessibilityManager2.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.touchExplorationStateListener);
            }
        });
        this.semanticsChangeChecker = new Runnable() { // from class: androidx.compose.ui.platform.j
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeViewAccessibilityDelegateCompat.m20925E0(this.f29426b);
            }
        };
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new Function1<ScrollObservationScope, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m21031b(ScrollObservationScope scrollObservationScope) {
                this.f28883g.m20923D0(scrollObservationScope);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21031b((ScrollObservationScope) obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: A0 */
    private static final boolean m20917A0(ScrollAxisRange scrollAxisRange) {
        return (((Number) scrollAxisRange.getValue().invoke()).floatValue() < ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() && !scrollAxisRange.getReverseScrolling()) || (((Number) scrollAxisRange.getValue().invoke()).floatValue() > 0.0f && scrollAxisRange.getReverseScrolling());
    }

    /* JADX INFO: renamed from: B0 */
    private final boolean m20919B0(int id, List oldScrollObservationScopes) {
        boolean z2;
        ScrollObservationScope scrollObservationScopeM21390a = SemanticsUtils_androidKt.m21390a(oldScrollObservationScopes, id);
        if (scrollObservationScopeM21390a != null) {
            z2 = false;
        } else {
            scrollObservationScopeM21390a = new ScrollObservationScope(id, this.scrollObservationScopes, null, null, null, null);
            z2 = true;
        }
        this.scrollObservationScopes.add(scrollObservationScopeM21390a);
        return z2;
    }

    /* JADX INFO: renamed from: C0 */
    private final boolean m20921C0(int virtualViewId) {
        if (!m20986r0() || m20979n0(virtualViewId)) {
            return false;
        }
        int i3 = this.focusedVirtualViewId;
        if (i3 != Integer.MIN_VALUE) {
            m20935J0(this, i3, 65536, null, null, 12, null);
        }
        this.focusedVirtualViewId = virtualViewId;
        this.view.invalidate();
        m20935J0(this, virtualViewId, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public final void m20923D0(final ScrollObservationScope scrollObservationScope) {
        if (scrollObservationScope.mo19938l0()) {
            this.view.getSnapshotObserver().m20707i(scrollObservationScope, this.scheduleScrollEventIfNeededLambda, new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168266invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168266invoke() {
                    SemanticsNode semanticsNode;
                    LayoutNode layoutNode;
                    ScrollAxisRange horizontalScrollAxisRange = scrollObservationScope.getHorizontalScrollAxisRange();
                    ScrollAxisRange verticalScrollAxisRange = scrollObservationScope.getVerticalScrollAxisRange();
                    Float oldXValue = scrollObservationScope.getOldXValue();
                    Float oldYValue = scrollObservationScope.getOldYValue();
                    float fFloatValue = (horizontalScrollAxisRange == null || oldXValue == null) ? 0.0f : ((Number) horizontalScrollAxisRange.getValue().invoke()).floatValue() - oldXValue.floatValue();
                    float fFloatValue2 = (verticalScrollAxisRange == null || oldYValue == null) ? 0.0f : ((Number) verticalScrollAxisRange.getValue().invoke()).floatValue() - oldYValue.floatValue();
                    if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                        int iM20927F0 = this.m20927F0(scrollObservationScope.getSemanticsNodeId());
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) this.m20964a0().m2279c(this.focusedVirtualViewId);
                        if (semanticsNodeWithAdjustedBounds != null) {
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this;
                            try {
                                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI;
                                if (accessibilityNodeInfoCompat != null) {
                                    accessibilityNodeInfoCompat.m28375l0(androidComposeViewAccessibilityDelegateCompat.m20938L(semanticsNodeWithAdjustedBounds));
                                    Unit unit = Unit.f175455a;
                                }
                            } catch (IllegalStateException unused) {
                                Unit unit2 = Unit.f175455a;
                            }
                        }
                        this.getView().invalidate();
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) this.m20964a0().m2279c(iM20927F0);
                        if (semanticsNodeWithAdjustedBounds2 != null && (semanticsNode = semanticsNodeWithAdjustedBounds2.getSemanticsNode()) != null && (layoutNode = semanticsNode.getLayoutNode()) != null) {
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = this;
                            if (horizontalScrollAxisRange != null) {
                                androidComposeViewAccessibilityDelegateCompat2.pendingHorizontalScrollEvents.m2401t(iM20927F0, horizontalScrollAxisRange);
                            }
                            if (verticalScrollAxisRange != null) {
                                androidComposeViewAccessibilityDelegateCompat2.pendingVerticalScrollEvents.m2401t(iM20927F0, verticalScrollAxisRange);
                            }
                            androidComposeViewAccessibilityDelegateCompat2.m20988s0(layoutNode);
                        }
                    }
                    if (horizontalScrollAxisRange != null) {
                        scrollObservationScope.m21383g((Float) horizontalScrollAxisRange.getValue().invoke());
                    }
                    if (verticalScrollAxisRange != null) {
                        scrollObservationScope.m21384h((Float) verticalScrollAxisRange.getValue().invoke());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final void m20925E0(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        Trace.beginSection("measureAndLayout");
        try {
            AbstractC1643d.m20759c(androidComposeViewAccessibilityDelegateCompat.view, false, 1, null);
            Unit unit = Unit.f175455a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                androidComposeViewAccessibilityDelegateCompat.m20944P();
                Trace.endSection();
                androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges = false;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final int m20927F0(int id) {
        if (id == this.view.getSemanticsOwner().m21793a().getId()) {
            return -1;
        }
        return id;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[LOOP:1: B:15:0x0054->B:28:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[EDGE_INSN: B:42:0x0097->B:29:0x0097 BREAK  A[LOOP:1: B:15:0x0054->B:28:0x0094], SYNTHETIC] */
    /* JADX INFO: renamed from: G0 */
    private final void m20929G0(SemanticsNode newNode, SemanticsNodeCopy oldNode) {
        MutableIntSet mutableIntSetM2294b = IntSetKt.m2294b();
        List listM21773t = newNode.m21773t();
        int size = listM21773t.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM21773t.get(i3);
            if (m20964a0().m2277a(semanticsNode.getId())) {
                if (!oldNode.getChildren().m2289a(semanticsNode.getId())) {
                    m20988s0(newNode.getLayoutNode());
                    return;
                }
                mutableIntSetM2294b.m2411f(semanticsNode.getId());
            }
        }
        MutableIntSet children = oldNode.getChildren();
        int[] iArr = children.elements;
        long[] jArr = children.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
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
                        if ((255 & j3) < 128 && !mutableIntSetM2294b.m2289a(iArr[(i4 << 3) + i6])) {
                            m20988s0(newNode.getLayoutNode());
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
            if (m20964a0().m2277a(semanticsNode2.getId())) {
                Object objM2279c = this.previousSemanticsNodes.m2279c(semanticsNode2.getId());
                Intrinsics.m151741g(objM2279c);
                m20929G0(semanticsNode2, (SemanticsNodeCopy) objM2279c);
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final boolean m20931H0(AccessibilityEvent event) {
        if (!m21012p0()) {
            return false;
        }
        if (event.getEventType() == 2048 || event.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return ((Boolean) this.onSendAccessibilityEvent.invoke(event)).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    /* JADX INFO: renamed from: I0 */
    private final boolean m20933I0(int virtualViewId, int eventType, Integer contentChangeType, List contentDescription) {
        if (virtualViewId == Integer.MIN_VALUE || !m21012p0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM20948R = m20948R(virtualViewId, eventType);
        if (contentChangeType != null) {
            accessibilityEventM20948R.setContentChangeTypes(contentChangeType.intValue());
        }
        if (contentDescription != null) {
            accessibilityEventM20948R.setContentDescription(ListUtilsKt.m23729e(contentDescription, StringUtils.COMMA, null, null, 0, null, null, 62, null));
        }
        Trace.beginSection("sendEvent");
        try {
            return m20931H0(accessibilityEventM20948R);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: J0 */
    static /* synthetic */ boolean m20935J0(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i3, int i4, Integer num, List list, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            num = null;
        }
        if ((i5 & 8) != 0) {
            list = null;
        }
        return androidComposeViewAccessibilityDelegateCompat.m20933I0(i3, i4, num, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m20936K(int virtualViewId, AccessibilityNodeInfoCompat info, String extraDataKey, Bundle arguments) {
        SemanticsNode semanticsNode;
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) m20964a0().m2279c(virtualViewId);
        if (semanticsNodeWithAdjustedBounds == null || (semanticsNode = semanticsNodeWithAdjustedBounds.getSemanticsNode()) == null) {
            return;
        }
        String strM20975i0 = m20975i0(semanticsNode);
        if (Intrinsics.m151739e(extraDataKey, this.ExtraDataTestTraversalBeforeVal)) {
            int iM2250e = this.idToBeforeMap.m2250e(virtualViewId, -1);
            if (iM2250e != -1) {
                info.m28393v().putInt(extraDataKey, iM2250e);
                return;
            }
            return;
        }
        if (Intrinsics.m151739e(extraDataKey, this.ExtraDataTestTraversalAfterVal)) {
            int iM2250e2 = this.idToAfterMap.m2250e(virtualViewId, -1);
            if (iM2250e2 != -1) {
                info.m28393v().putInt(extraDataKey, iM2250e2);
                return;
            }
            return;
        }
        if (!semanticsNode.getUnmergedConfig().m21733d(SemanticsActions.f29525a.m21713i()) || arguments == null || !Intrinsics.m151739e(extraDataKey, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            SemanticsConfiguration unmergedConfig = semanticsNode.getUnmergedConfig();
            SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
            if (!unmergedConfig.m21733d(semanticsProperties.m21796C()) || arguments == null || !Intrinsics.m151739e(extraDataKey, "androidx.compose.ui.semantics.testTag")) {
                if (Intrinsics.m151739e(extraDataKey, "androidx.compose.ui.semantics.id")) {
                    info.m28393v().putInt(extraDataKey, semanticsNode.getId());
                    return;
                }
                return;
            } else {
                String str = (String) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21796C());
                if (str != null) {
                    info.m28393v().putCharSequence(extraDataKey, str);
                    return;
                }
                return;
            }
        }
        int i3 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i4 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i4 > 0 && i3 >= 0) {
            if (i3 < (strM20975i0 != null ? strM20975i0.length() : Integer.MAX_VALUE)) {
                TextLayoutResult textLayoutResultM21394e = SemanticsUtils_androidKt.m21394e(semanticsNode.getUnmergedConfig());
                if (textLayoutResultM21394e == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = i3 + i5;
                    if (i6 >= textLayoutResultM21394e.getLayoutInput().getText().length()) {
                        arrayList.add(null);
                    } else {
                        arrayList.add(m20965a1(semanticsNode, textLayoutResultM21394e.m22351d(i6)));
                    }
                }
                info.m28393v().putParcelableArray(extraDataKey, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* JADX INFO: renamed from: K0 */
    private final void m20937K0(int semanticsNodeId, int contentChangeType, String title) {
        AccessibilityEvent accessibilityEventM20948R = m20948R(m20927F0(semanticsNodeId), 32);
        accessibilityEventM20948R.setContentChangeTypes(contentChangeType);
        if (title != null) {
            accessibilityEventM20948R.getText().add(title);
        }
        m20931H0(accessibilityEventM20948R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final android.graphics.Rect m20938L(SemanticsNodeWithAdjustedBounds node) {
        android.graphics.Rect adjustedBounds = node.getAdjustedBounds();
        long jMo19486z = this.view.mo19486z(OffsetKt.m17475a(adjustedBounds.left, adjustedBounds.top));
        long jMo19486z2 = this.view.mo19486z(OffsetKt.m17475a(adjustedBounds.right, adjustedBounds.bottom));
        return new android.graphics.Rect((int) Math.floor(Offset.m17462m(jMo19486z)), (int) Math.floor(Offset.m17463n(jMo19486z)), (int) Math.ceil(Offset.m17462m(jMo19486z2)), (int) Math.ceil(Offset.m17463n(jMo19486z2)));
    }

    /* JADX INFO: renamed from: L0 */
    private final void m20939L0(int semanticsNodeId) {
        PendingTextTraversedEvent pendingTextTraversedEvent = this.pendingTextTraversedEvent;
        if (pendingTextTraversedEvent != null) {
            if (semanticsNodeId != pendingTextTraversedEvent.getNode().getId()) {
                return;
            }
            if (SystemClock.uptimeMillis() - pendingTextTraversedEvent.getTraverseTime() <= 1000) {
                AccessibilityEvent accessibilityEventM20948R = m20948R(m20927F0(pendingTextTraversedEvent.getNode().getId()), 131072);
                accessibilityEventM20948R.setFromIndex(pendingTextTraversedEvent.getFromIndex());
                accessibilityEventM20948R.setToIndex(pendingTextTraversedEvent.getToIndex());
                accessibilityEventM20948R.setAction(pendingTextTraversedEvent.getAction());
                accessibilityEventM20948R.setMovementGranularity(pendingTextTraversedEvent.getGranularity());
                accessibilityEventM20948R.getText().add(m20975i0(pendingTextTraversedEvent.getNode()));
                m20931H0(accessibilityEventM20948R);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x057d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0619  */
    /* JADX INFO: renamed from: M0 */
    private final void m20940M0(IntObjectMap newSemanticsNodes) {
        int i3;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        char c3;
        SemanticsNode semanticsNode;
        int i7;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList3;
        int[] iArr3;
        long[] jArr3;
        AccessibilityEvent accessibilityEventM20953U;
        IntObjectMap intObjectMap = newSemanticsNodes;
        ArrayList arrayList4 = new ArrayList(this.scrollObservationScopes);
        this.scrollObservationScopes.clear();
        int[] iArr4 = intObjectMap.keys;
        long[] jArr4 = intObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j3 = jArr4[i11];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                long j4 = j3;
                int i14 = 0;
                while (i14 < i13) {
                    if ((j4 & 255) < 128) {
                        int i15 = iArr4[(i11 << 3) + i14];
                        SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) this.previousSemanticsNodes.m2279c(i15);
                        if (semanticsNodeCopy == null) {
                            i4 = i14;
                            i5 = i13;
                            i6 = i11;
                            arrayList2 = arrayList4;
                            iArr2 = iArr4;
                            jArr2 = jArr4;
                            c3 = '\b';
                        } else {
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) intObjectMap.m2279c(i15);
                            SemanticsNode semanticsNode2 = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getSemanticsNode() : null;
                            if (semanticsNode2 == null) {
                                InlineClassHelperKt.m19570c("no value for specified key");
                                throw new KotlinNothingValueException();
                            }
                            boolean zM21050n = false;
                            for (Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry : semanticsNode2.getUnmergedConfig()) {
                                SemanticsPropertyKey<?> key = entry.getKey();
                                SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
                                if (((Intrinsics.m151739e(key, semanticsProperties.m21813k()) || Intrinsics.m151739e(entry.getKey(), semanticsProperties.m21802I())) ? m20919B0(i15, arrayList4) : false) || !Intrinsics.m151739e(entry.getValue(), SemanticsConfigurationKt.m21744a(semanticsNodeCopy.getUnmergedConfig(), entry.getKey()))) {
                                    SemanticsPropertyKey<?> key2 = entry.getKey();
                                    if (Intrinsics.m151739e(key2, semanticsProperties.m21824v())) {
                                        Object value = entry.getValue();
                                        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.String");
                                        String str = (String) value;
                                        if (semanticsNodeCopy.getUnmergedConfig().m21733d(semanticsProperties.m21824v())) {
                                            m20937K0(i15, i12, str);
                                        }
                                        semanticsNode = semanticsNode2;
                                        i9 = i15;
                                        i7 = i14;
                                        i8 = i13;
                                        i10 = i11;
                                        arrayList3 = arrayList4;
                                        iArr3 = iArr4;
                                        jArr3 = jArr4;
                                        i15 = i9;
                                        i13 = i8;
                                        i11 = i10;
                                        i14 = i7;
                                        arrayList4 = arrayList3;
                                        semanticsNode2 = semanticsNode;
                                        iArr4 = iArr3;
                                        jArr4 = jArr3;
                                        i12 = 8;
                                    } else {
                                        if (Intrinsics.m151739e(key2, semanticsProperties.m21795B()) ? true : Intrinsics.m151739e(key2, semanticsProperties.m21800G())) {
                                            semanticsNode = semanticsNode2;
                                            int i16 = i15;
                                            i7 = i14;
                                            i8 = i13;
                                            i10 = i11;
                                            m20935J0(this, m20927F0(i15), C13781a.f101803n, 64, null, 8, null);
                                            m20935J0(this, m20927F0(i16), C13781a.f101803n, 0, null, 8, null);
                                            i9 = i16;
                                        } else {
                                            semanticsNode = semanticsNode2;
                                            int i17 = i15;
                                            i7 = i14;
                                            i8 = i13;
                                            if (Intrinsics.m151739e(key2, semanticsProperties.m21826x())) {
                                                m20935J0(this, m20927F0(i17), C13781a.f101803n, 64, null, 8, null);
                                                m20935J0(this, m20927F0(i17), C13781a.f101803n, 0, null, 8, null);
                                                arrayList3 = arrayList4;
                                                iArr3 = iArr4;
                                                jArr3 = jArr4;
                                                i9 = i17;
                                                i10 = i11;
                                            } else if (Intrinsics.m151739e(key2, semanticsProperties.m21794A())) {
                                                Role role = (Role) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21827y());
                                                if (!(role == null ? false : Role.m21690k(role.getValue(), Role.INSTANCE.m21700g()))) {
                                                    i9 = i17;
                                                    m20935J0(this, m20927F0(i17), C13781a.f101803n, 64, null, 8, null);
                                                    m20935J0(this, m20927F0(i9), C13781a.f101803n, 0, null, 8, null);
                                                    i10 = i11;
                                                } else if (Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21794A()), Boolean.TRUE)) {
                                                    AccessibilityEvent accessibilityEventM20948R = m20948R(m20927F0(i17), 4);
                                                    SemanticsNode semanticsNodeM21760a = semanticsNode.m21760a();
                                                    List list = (List) SemanticsConfigurationKt.m21744a(semanticsNodeM21760a.m21767n(), semanticsProperties.m21806d());
                                                    String strM23729e = list != null ? ListUtilsKt.m23729e(list, StringUtils.COMMA, null, null, 0, null, null, 62, null) : null;
                                                    List list2 = (List) SemanticsConfigurationKt.m21744a(semanticsNodeM21760a.m21767n(), semanticsProperties.m21797D());
                                                    String strM23729e2 = list2 != null ? ListUtilsKt.m23729e(list2, StringUtils.COMMA, null, null, 0, null, null, 62, null) : null;
                                                    if (strM23729e != null) {
                                                        accessibilityEventM20948R.setContentDescription(strM23729e);
                                                        Unit unit = Unit.f175455a;
                                                    }
                                                    if (strM23729e2 != null) {
                                                        accessibilityEventM20948R.getText().add(strM23729e2);
                                                    }
                                                    m20931H0(accessibilityEventM20948R);
                                                    i9 = i17;
                                                    i10 = i11;
                                                } else {
                                                    m20935J0(this, m20927F0(i17), C13781a.f101803n, 0, null, 8, null);
                                                    i10 = i11;
                                                    arrayList3 = arrayList4;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    i9 = i17;
                                                }
                                            } else {
                                                i9 = i17;
                                                i10 = i11;
                                                if (Intrinsics.m151739e(key2, semanticsProperties.m21806d())) {
                                                    int iM20927F0 = m20927F0(i9);
                                                    Object value2 = entry.getValue();
                                                    Intrinsics.m151742h(value2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                    m20933I0(iM20927F0, C13781a.f101803n, 4, (List) value2);
                                                } else if (!Intrinsics.m151739e(key2, semanticsProperties.m21809g())) {
                                                    arrayList3 = arrayList4;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    if (Intrinsics.m151739e(key2, semanticsProperties.m21798E())) {
                                                        AnnotatedString annotatedStringM20977k0 = m20977k0(semanticsNode.getUnmergedConfig());
                                                        String str2 = "";
                                                        if (annotatedStringM20977k0 != null) {
                                                            String text = annotatedStringM20977k0.getText();
                                                            str2 = "";
                                                            if (text != null) {
                                                                str2 = text;
                                                            }
                                                        }
                                                        long packedValue = ((TextRange) semanticsNode.getUnmergedConfig().m21736h(semanticsProperties.m21798E())).getPackedValue();
                                                        m20931H0(m20953U(m20927F0(i9), Integer.valueOf(TextRange.m22395n(packedValue)), Integer.valueOf(TextRange.m22390i(packedValue)), Integer.valueOf(str2.length()), m20969e1(str2, DefaultOggSeeker.MATCH_BYTE_RANGE)));
                                                        m20939L0(semanticsNode.getId());
                                                    } else if (Intrinsics.m151739e(key2, semanticsProperties.m21813k()) ? true : Intrinsics.m151739e(key2, semanticsProperties.m21802I())) {
                                                        m20988s0(semanticsNode.getLayoutNode());
                                                        ScrollObservationScope scrollObservationScopeM21390a = SemanticsUtils_androidKt.m21390a(this.scrollObservationScopes, i9);
                                                        Intrinsics.m151741g(scrollObservationScopeM21390a);
                                                        scrollObservationScopeM21390a.m21382f((ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21813k()));
                                                        scrollObservationScopeM21390a.m21385i((ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21802I()));
                                                        m20923D0(scrollObservationScopeM21390a);
                                                    } else if (Intrinsics.m151739e(key2, semanticsProperties.m21811i())) {
                                                        Object value3 = entry.getValue();
                                                        Intrinsics.m151742h(value3, "null cannot be cast to non-null type kotlin.Boolean");
                                                        if (((Boolean) value3).booleanValue()) {
                                                            m20931H0(m20948R(m20927F0(semanticsNode.getId()), 8));
                                                        }
                                                        m20935J0(this, m20927F0(semanticsNode.getId()), C13781a.f101803n, 0, null, 8, null);
                                                    } else {
                                                        SemanticsActions semanticsActions = SemanticsActions.f29525a;
                                                        if (Intrinsics.m151739e(key2, semanticsActions.m21708d())) {
                                                            List list3 = (List) semanticsNode.getUnmergedConfig().m21736h(semanticsActions.m21708d());
                                                            List list4 = (List) SemanticsConfigurationKt.m21744a(semanticsNodeCopy.getUnmergedConfig(), semanticsActions.m21708d());
                                                            if (list4 != null) {
                                                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                int size = list3.size();
                                                                for (int i18 = 0; i18 < size; i18++) {
                                                                    linkedHashSet.add(((CustomAccessibilityAction) list3.get(i18)).getLabel());
                                                                }
                                                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                int size2 = list4.size();
                                                                for (int i19 = 0; i19 < size2; i19++) {
                                                                    linkedHashSet2.add(((CustomAccessibilityAction) list4.get(i19)).getLabel());
                                                                }
                                                                if (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) {
                                                                    zM21050n = false;
                                                                } else {
                                                                    zM21050n = true;
                                                                }
                                                            } else if (!list3.isEmpty()) {
                                                                i15 = i9;
                                                                i13 = i8;
                                                                i11 = i10;
                                                                i14 = i7;
                                                                arrayList4 = arrayList3;
                                                                semanticsNode2 = semanticsNode;
                                                                iArr4 = iArr3;
                                                                jArr4 = jArr3;
                                                                i12 = 8;
                                                                zM21050n = true;
                                                            }
                                                        } else {
                                                            if (entry.getValue() instanceof AccessibilityAction) {
                                                                Object value4 = entry.getValue();
                                                                Intrinsics.m151742h(value4, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21044h((AccessibilityAction) value4, SemanticsConfigurationKt.m21744a(semanticsNodeCopy.getUnmergedConfig(), entry.getKey()))) {
                                                                    zM21050n = false;
                                                                }
                                                            }
                                                            zM21050n = true;
                                                        }
                                                    }
                                                } else if (semanticsNode.getUnmergedConfig().m21733d(SemanticsActions.f29525a.m21729y())) {
                                                    AnnotatedString annotatedStringM20977k1 = m20977k0(semanticsNodeCopy.getUnmergedConfig());
                                                    if (annotatedStringM20977k1 == null) {
                                                        annotatedStringM20977k1 = "";
                                                    }
                                                    AnnotatedString annotatedStringM20977k2 = m20977k0(semanticsNode.getUnmergedConfig());
                                                    AnnotatedString annotatedString = annotatedStringM20977k2 != null ? annotatedStringM20977k2 : "";
                                                    CharSequence charSequenceM20969e1 = m20969e1(annotatedString, DefaultOggSeeker.MATCH_BYTE_RANGE);
                                                    int length2 = annotatedStringM20977k1.length();
                                                    int length3 = annotatedString.length();
                                                    int iH = RangesKt.m151907h(length2, length3);
                                                    int i20 = 0;
                                                    while (true) {
                                                        if (i20 >= iH) {
                                                            arrayList3 = arrayList4;
                                                            break;
                                                        }
                                                        arrayList3 = arrayList4;
                                                        if (annotatedStringM20977k1.charAt(i20) != annotatedString.charAt(i20)) {
                                                            break;
                                                        }
                                                        i20++;
                                                        arrayList4 = arrayList3;
                                                    }
                                                    iArr3 = iArr4;
                                                    int i21 = 0;
                                                    while (i21 < iH - i20 && annotatedStringM20977k1.charAt((length2 - 1) - i21) == annotatedString.charAt((length3 - 1) - i21)) {
                                                        i21++;
                                                    }
                                                    int i22 = (length2 - i21) - i20;
                                                    int i23 = (length3 - i21) - i20;
                                                    SemanticsConfiguration unmergedConfig = semanticsNodeCopy.getUnmergedConfig();
                                                    SemanticsProperties semanticsProperties2 = SemanticsProperties.f29582a;
                                                    boolean zM21733d = unmergedConfig.m21733d(semanticsProperties2.m21825w());
                                                    boolean zM21733d2 = semanticsNode.getUnmergedConfig().m21733d(semanticsProperties2.m21825w());
                                                    jArr3 = jArr4;
                                                    boolean zM21733d3 = semanticsNodeCopy.getUnmergedConfig().m21733d(semanticsProperties2.m21809g());
                                                    boolean z2 = zM21733d3 && !zM21733d && zM21733d2;
                                                    boolean z3 = zM21733d3 && zM21733d && !zM21733d2;
                                                    if (z2 || z3) {
                                                        accessibilityEventM20953U = m20953U(m20927F0(i9), 0, 0, Integer.valueOf(length3), charSequenceM20969e1);
                                                    } else {
                                                        accessibilityEventM20953U = m20948R(m20927F0(i9), 16);
                                                        accessibilityEventM20953U.setFromIndex(i20);
                                                        accessibilityEventM20953U.setRemovedCount(i22);
                                                        accessibilityEventM20953U.setAddedCount(i23);
                                                        accessibilityEventM20953U.setBeforeText(annotatedStringM20977k1);
                                                        accessibilityEventM20953U.getText().add(charSequenceM20969e1);
                                                    }
                                                    accessibilityEventM20953U.setClassName("android.widget.EditText");
                                                    m20931H0(accessibilityEventM20953U);
                                                    if (z2 || z3) {
                                                        long packedValue2 = ((TextRange) semanticsNode.getUnmergedConfig().m21736h(semanticsProperties2.m21798E())).getPackedValue();
                                                        accessibilityEventM20953U.setFromIndex(TextRange.m22395n(packedValue2));
                                                        accessibilityEventM20953U.setToIndex(TextRange.m22390i(packedValue2));
                                                        m20931H0(accessibilityEventM20953U);
                                                    }
                                                } else {
                                                    arrayList3 = arrayList4;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    m20935J0(this, m20927F0(i9), C13781a.f101803n, 2, null, 8, null);
                                                }
                                            }
                                            i15 = i9;
                                            i13 = i8;
                                            i11 = i10;
                                            i14 = i7;
                                            arrayList4 = arrayList3;
                                            semanticsNode2 = semanticsNode;
                                            iArr4 = iArr3;
                                            jArr4 = jArr3;
                                            i12 = 8;
                                        }
                                        arrayList3 = arrayList4;
                                        iArr3 = iArr4;
                                        jArr3 = jArr4;
                                        i15 = i9;
                                        i13 = i8;
                                        i11 = i10;
                                        i14 = i7;
                                        arrayList4 = arrayList3;
                                        semanticsNode2 = semanticsNode;
                                        iArr4 = iArr3;
                                        jArr4 = jArr3;
                                        i12 = 8;
                                    }
                                } else {
                                    semanticsNode = semanticsNode2;
                                    i9 = i15;
                                    i7 = i14;
                                    i8 = i13;
                                    i10 = i11;
                                    arrayList3 = arrayList4;
                                    iArr3 = iArr4;
                                    jArr3 = jArr4;
                                    i15 = i9;
                                    i13 = i8;
                                    i11 = i10;
                                    i14 = i7;
                                    arrayList4 = arrayList3;
                                    semanticsNode2 = semanticsNode;
                                    iArr4 = iArr3;
                                    jArr4 = jArr3;
                                    i12 = 8;
                                }
                            }
                            SemanticsNode semanticsNode3 = semanticsNode2;
                            int i24 = i15;
                            i4 = i14;
                            i5 = i13;
                            i6 = i11;
                            arrayList2 = arrayList4;
                            iArr2 = iArr4;
                            jArr2 = jArr4;
                            c3 = '\b';
                            if (!zM21050n) {
                                zM21050n = AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21050n(semanticsNode3, semanticsNodeCopy.getUnmergedConfig());
                            }
                            if (zM21050n) {
                                m20935J0(this, m20927F0(i24), C13781a.f101803n, 0, null, 8, null);
                            }
                        }
                    } else {
                        i4 = i14;
                        i5 = i13;
                        i6 = i11;
                        arrayList2 = arrayList4;
                        iArr2 = iArr4;
                        jArr2 = jArr4;
                        c3 = '\b';
                    }
                    j4 >>= c3;
                    i14 = i4 + 1;
                    intObjectMap = newSemanticsNodes;
                    i13 = i5;
                    i11 = i6;
                    arrayList4 = arrayList2;
                    iArr4 = iArr2;
                    jArr4 = jArr2;
                    i12 = 8;
                }
                i3 = i11;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr4;
                if (i13 != 8) {
                    return;
                }
            } else {
                i3 = i11;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr4;
            }
            if (i3 == length) {
                return;
            }
            i11 = i3 + 1;
            intObjectMap = newSemanticsNodes;
            arrayList4 = arrayList;
            iArr4 = iArr;
            jArr4 = jArr;
        }
    }

    /* JADX INFO: renamed from: N0 */
    private final void m20941N0(LayoutNode layoutNode, MutableIntSet subtreeChangedSemanticsNodesIds) {
        SemanticsConfiguration semanticsConfigurationM20162I;
        LayoutNode layoutNodeM21047k;
        if (layoutNode.m20171L0() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            if (!layoutNode.getNodes().m20520q(NodeKind.m20631a(8))) {
                layoutNode = AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21047k(layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(LayoutNode layoutNode2) {
                        return Boolean.valueOf(layoutNode2.getNodes().m20520q(NodeKind.m20631a(8)));
                    }
                });
            }
            if (layoutNode == null || (semanticsConfigurationM20162I = layoutNode.m20162I()) == null) {
                return;
            }
            if (!semanticsConfigurationM20162I.getIsMergingSemanticsOfDescendants() && (layoutNodeM21047k = AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21047k(layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(LayoutNode layoutNode2) {
                    SemanticsConfiguration semanticsConfigurationM20162I2 = layoutNode2.m20162I();
                    boolean z2 = false;
                    if (semanticsConfigurationM20162I2 != null && semanticsConfigurationM20162I2.getIsMergingSemanticsOfDescendants()) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            })) != null) {
                layoutNode = layoutNodeM21047k;
            }
            int semanticsId = layoutNode.getSemanticsId();
            if (subtreeChangedSemanticsNodesIds.m2411f(semanticsId)) {
                m20935J0(this, m20927F0(semanticsId), C13781a.f101803n, 1, null, 8, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX INFO: renamed from: O */
    private final boolean m20942O(IntObjectMap currentSemanticsNodes, boolean vertical, int direction, long position) {
        SemanticsPropertyKey semanticsPropertyKeyM21813k;
        boolean z2;
        ScrollAxisRange scrollAxisRange;
        if (Offset.m17459j(position, Offset.INSTANCE.m17473b()) || !Offset.m17465p(position)) {
            return false;
        }
        if (vertical) {
            semanticsPropertyKeyM21813k = SemanticsProperties.f29582a.m21802I();
        } else {
            if (vertical) {
                throw new NoWhenBranchMatchedException();
            }
            semanticsPropertyKeyM21813k = SemanticsProperties.f29582a.m21813k();
        }
        Object[] objArr = currentSemanticsNodes.values;
        long[] jArr = currentSemanticsNodes.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            boolean z3 = false;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j3 & 255) < 128) {
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) objArr[(i3 << 3) + i5];
                            if (RectHelper_androidKt.m18087e(semanticsNodeWithAdjustedBounds.getAdjustedBounds()).m17488f(position) && (scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNodeWithAdjustedBounds.getSemanticsNode().getUnmergedConfig(), semanticsPropertyKeyM21813k)) != null) {
                                int i6 = scrollAxisRange.getReverseScrolling() ? -direction : direction;
                                if (direction == 0 && scrollAxisRange.getReverseScrolling()) {
                                    i6 = -1;
                                }
                                if (i6 < 0) {
                                    if (((Number) scrollAxisRange.getValue().invoke()).floatValue() > 0.0f) {
                                        z3 = true;
                                    }
                                } else if (((Number) scrollAxisRange.getValue().invoke()).floatValue() < ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue()) {
                                    z3 = true;
                                }
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        return z3;
                    }
                }
                if (i3 != length) {
                    i3++;
                } else {
                    z2 = z3;
                }
            }
        } else {
            z2 = false;
        }
        return z2;
    }

    /* JADX INFO: renamed from: O0 */
    private final void m20943O0(LayoutNode layoutNode) {
        if (layoutNode.m20171L0() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int semanticsId = layoutNode.getSemanticsId();
            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) this.pendingHorizontalScrollEvents.m2279c(semanticsId);
            ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) this.pendingVerticalScrollEvents.m2279c(semanticsId);
            if (scrollAxisRange == null && scrollAxisRange2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventM20948R = m20948R(semanticsId, 4096);
            if (scrollAxisRange != null) {
                accessibilityEventM20948R.setScrollX((int) ((Number) scrollAxisRange.getValue().invoke()).floatValue());
                accessibilityEventM20948R.setMaxScrollX((int) ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue());
            }
            if (scrollAxisRange2 != null) {
                accessibilityEventM20948R.setScrollY((int) ((Number) scrollAxisRange2.getValue().invoke()).floatValue());
                accessibilityEventM20948R.setMaxScrollY((int) ((Number) scrollAxisRange2.getMaxValue().invoke()).floatValue());
            }
            m20931H0(accessibilityEventM20948R);
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m20944P() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m21012p0()) {
                m20929G0(this.view.getSemanticsOwner().m21793a(), this.previousSemanticsRoot);
            }
            Unit unit = Unit.f175455a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m20940M0(m20964a0());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m20973g1();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m20945P0(SemanticsNode node, int start, int end, boolean traversalMode) {
        String strM20975i0;
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsActions semanticsActions = SemanticsActions.f29525a;
        if (unmergedConfig.m21733d(semanticsActions.m21728x()) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(node)) {
            Function3 function3 = (Function3) ((AccessibilityAction) node.getUnmergedConfig().m21736h(semanticsActions.m21728x())).getAction();
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(start), Integer.valueOf(end), Boolean.valueOf(traversalMode))).booleanValue();
            }
            return false;
        }
        if ((start == end && end == this.accessibilityCursorPosition) || (strM20975i0 = m20975i0(node)) == null) {
            return false;
        }
        if (start < 0 || start != end || end > strM20975i0.length()) {
            start = -1;
        }
        this.accessibilityCursorPosition = start;
        boolean z2 = strM20975i0.length() > 0;
        m20931H0(m20953U(m20927F0(node.getId()), z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(strM20975i0.length()) : null, strM20975i0));
        m20939L0(node.getId());
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m20946Q(int virtualViewId) {
        if (!m20979n0(virtualViewId)) {
            return false;
        }
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.currentlyFocusedANI = null;
        this.view.invalidate();
        m20935J0(this, virtualViewId, 65536, null, null, 12, null);
        return true;
    }

    /* JADX INFO: renamed from: Q0 */
    private final void m20947Q0(SemanticsNode node, AccessibilityNodeInfoCompat info) {
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (unmergedConfig.m21733d(semanticsProperties.m21810h())) {
            info.m28392u0(true);
            info.m28399y0((CharSequence) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21810h()));
        }
    }

    /* JADX INFO: renamed from: R */
    private final AccessibilityEvent m20948R(int virtualViewId, int eventType) {
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(eventType);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.view.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.view, virtualViewId);
        if (m21012p0() && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) m20964a0().m2279c(virtualViewId)) != null) {
            accessibilityEventObtain.setPassword(semanticsNodeWithAdjustedBounds.getSemanticsNode().getUnmergedConfig().m21733d(SemanticsProperties.f29582a.m21825w()));
        }
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: R0 */
    private final void m20949R0(SemanticsNode node, AccessibilityNodeInfoCompat info) {
        info.m28379n0(m20970f0(node));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final AccessibilityNodeInfoCompat m20950S(int virtualViewId) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        AndroidComposeView.ViewTreeOwners viewTreeOwners = this.view.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.DESTROYED) {
            return null;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28293a0 = AccessibilityNodeInfoCompat.m28293a0();
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) m20964a0().m2279c(virtualViewId);
        if (semanticsNodeWithAdjustedBounds == null) {
            return null;
        }
        SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds.getSemanticsNode();
        if (virtualViewId == -1) {
            ViewParent parentForAccessibility = this.view.getParentForAccessibility();
            accessibilityNodeInfoCompatM28293a0.m28327L0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            SemanticsNode semanticsNodeM21771r = semanticsNode.m21771r();
            Integer numValueOf = semanticsNodeM21771r != null ? Integer.valueOf(semanticsNodeM21771r.getId()) : null;
            if (numValueOf == null) {
                InlineClassHelperKt.m19570c("semanticsNode " + virtualViewId + " has null parent");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numValueOf.intValue();
            accessibilityNodeInfoCompatM28293a0.m28329M0(this.view, iIntValue != this.view.getSemanticsOwner().m21793a().getId() ? iIntValue : -1);
        }
        accessibilityNodeInfoCompatM28293a0.m28347V0(this.view, virtualViewId);
        accessibilityNodeInfoCompatM28293a0.m28375l0(m20938L(semanticsNodeWithAdjustedBounds));
        m20998y0(virtualViewId, accessibilityNodeInfoCompatM28293a0, semanticsNode);
        return accessibilityNodeInfoCompatM28293a0;
    }

    /* JADX INFO: renamed from: T */
    private final String m20951T(SemanticsNode node) {
        Collection collection;
        CharSequence charSequence;
        SemanticsConfiguration semanticsConfigurationM21767n = node.m21760a().m21767n();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        Collection collection2 = (Collection) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21806d());
        if ((collection2 == null || collection2.isEmpty()) && (((collection = (Collection) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21797D())) == null || collection.isEmpty()) && ((charSequence = (CharSequence) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21809g())) == null || charSequence.length() == 0))) {
            return this.view.getContext().getResources().getString(R.string.f26005m);
        }
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    private final void m20952T0(SemanticsNode node, AccessibilityNodeInfoCompat info) {
        info.m28349W0(m20972g0(node));
    }

    /* JADX INFO: renamed from: U */
    private final AccessibilityEvent m20953U(int virtualViewId, Integer fromIndex, Integer toIndex, Integer itemCount, CharSequence text) {
        AccessibilityEvent accessibilityEventM20948R = m20948R(virtualViewId, Segment.SIZE);
        if (fromIndex != null) {
            accessibilityEventM20948R.setFromIndex(fromIndex.intValue());
        }
        if (toIndex != null) {
            accessibilityEventM20948R.setToIndex(toIndex.intValue());
        }
        if (itemCount != null) {
            accessibilityEventM20948R.setItemCount(itemCount.intValue());
        }
        if (text != null) {
            accessibilityEventM20948R.getText().add(text);
        }
        return accessibilityEventM20948R;
    }

    /* JADX INFO: renamed from: U0 */
    private final void m20954U0(SemanticsNode node, AccessibilityNodeInfoCompat info) {
        AnnotatedString annotatedStringM20974h0 = m20974h0(node);
        info.m28351X0(annotatedStringM20974h0 != null ? m20966b1(annotatedStringM20974h0) : null);
    }

    /* JADX INFO: renamed from: V0 */
    private final void m20955V0() {
        this.idToBeforeMap.m2375i();
        this.idToAfterMap.m2375i();
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) m20964a0().m2279c(-1);
        SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getSemanticsNode() : null;
        Intrinsics.m151741g(semanticsNode);
        List listM20963Z0 = m20963Z0(AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21048l(semanticsNode), CollectionsKt.m151048t(semanticsNode));
        int iP = CollectionsKt.m151044p(listM20963Z0);
        if (1 > iP) {
            return;
        }
        int i3 = 1;
        while (true) {
            int id = ((SemanticsNode) listM20963Z0.get(i3 - 1)).getId();
            int id2 = ((SemanticsNode) listM20963Z0.get(i3)).getId();
            this.idToBeforeMap.m2376q(id, id2);
            this.idToAfterMap.m2376q(id2, id);
            if (i3 == iP) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m20956W(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, boolean z2) {
        androidComposeViewAccessibilityDelegateCompat.enabledServices = z2 ? androidComposeViewAccessibilityDelegateCompat.accessibilityManager.getEnabledAccessibilityServiceList(-1) : CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: W0 */
    private final List m20957W0(boolean layoutIsRtl, ArrayList parentListToSort, MutableIntObjectMap containerChildrenMapping) {
        ArrayList arrayList = new ArrayList();
        int iP = CollectionsKt.m151044p(parentListToSort);
        int size = 0;
        if (iP >= 0) {
            int i3 = 0;
            while (true) {
                SemanticsNode semanticsNode = (SemanticsNode) parentListToSort.get(i3);
                if (i3 == 0 || !m20961Y0(arrayList, semanticsNode)) {
                    arrayList.add(new Pair(semanticsNode.m21764j(), CollectionsKt.m151048t(semanticsNode)));
                }
                if (i3 == iP) {
                    break;
                }
                i3++;
            }
        }
        CollectionsKt.m151059D(arrayList, TopBottomBoundsComparator.f28871b);
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Pair pair = (Pair) arrayList.get(i4);
            List list = (List) pair.m150682f();
            final Comparator comparator = layoutIsRtl ? RtlBoundsComparator.f28870b : LtrBoundsComparator.f28863b;
            final Comparator comparatorM20243b = LayoutNode.INSTANCE.m20243b();
            final Comparator comparator2 = new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int iCompare = comparator.compare(obj, obj2);
                    return iCompare != 0 ? iCompare : comparatorM20243b.compare(((SemanticsNode) obj).getLayoutNode(), ((SemanticsNode) obj2).getLayoutNode());
                }
            };
            CollectionsKt.m151059D(list, new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int iCompare = comparator2.compare(obj, obj2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.m151394d(Integer.valueOf(((SemanticsNode) obj).getId()), Integer.valueOf(((SemanticsNode) obj2).getId()));
                }
            });
            arrayList2.addAll((Collection) pair.m150682f());
        }
        final C1661xa214d580 c1661xa214d580 = new Function2<SemanticsNode, SemanticsNode, Integer>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(SemanticsNode semanticsNode2, SemanticsNode semanticsNode3) {
                SemanticsConfiguration unmergedConfig = semanticsNode2.getUnmergedConfig();
                SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
                return Integer.valueOf(Float.compare(((Number) unmergedConfig.m21737j(semanticsProperties.m21801H(), new Function0<Float>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(0.0f);
                    }
                })).floatValue(), ((Number) semanticsNode3.getUnmergedConfig().m21737j(semanticsProperties.m21801H(), new Function0<Float>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2.2
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(0.0f);
                    }
                })).floatValue()));
            }
        };
        CollectionsKt.m151059D(arrayList2, new Comparator() { // from class: androidx.compose.ui.platform.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AndroidComposeViewAccessibilityDelegateCompat.m20959X0(c1661xa214d580, obj, obj2);
            }
        });
        while (size <= CollectionsKt.m151044p(arrayList2)) {
            List list2 = (List) containerChildrenMapping.m2279c(((SemanticsNode) arrayList2.get(size)).getId());
            if (list2 != null) {
                if (m20984q0((SemanticsNode) arrayList2.get(size))) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: X */
    private final void m20958X(SemanticsNode currNode, ArrayList geometryList, MutableIntObjectMap containerMapToChildren) {
        boolean zM21048l = AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21048l(currNode);
        boolean zBooleanValue = ((Boolean) currNode.getUnmergedConfig().m21737j(SemanticsProperties.f29582a.m21821s(), new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$geometryDepthFirstSearch$isTraversalGroup$1
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        })).booleanValue();
        if ((zBooleanValue || m20984q0(currNode)) && m20964a0().m2278b(currNode.getId())) {
            geometryList.add(currNode);
        }
        if (zBooleanValue) {
            containerMapToChildren.m2401t(currNode.getId(), m20963Z0(zM21048l, CollectionsKt.m151143r1(currNode.m21765k())));
            return;
        }
        List listM21765k = currNode.m21765k();
        int size = listM21765k.size();
        for (int i3 = 0; i3 < size; i3++) {
            m20958X((SemanticsNode) listM21765k.get(i3), geometryList, containerMapToChildren);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final int m20959X0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: Y */
    private final int m20960Y(SemanticsNode node) {
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        return (unmergedConfig.m21733d(semanticsProperties.m21806d()) || !node.getUnmergedConfig().m21733d(semanticsProperties.m21798E())) ? this.accessibilityCursorPosition : TextRange.m22390i(((TextRange) node.getUnmergedConfig().m21736h(semanticsProperties.m21798E())).getPackedValue());
    }

    /* JADX INFO: renamed from: Y0 */
    private static final boolean m20961Y0(ArrayList arrayList, SemanticsNode semanticsNode) {
        float fM17499r = semanticsNode.m21764j().m17499r();
        float fM17490i = semanticsNode.m21764j().m17490i();
        boolean z2 = fM17499r >= fM17490i;
        int iP = CollectionsKt.m151044p(arrayList);
        if (iP >= 0) {
            int i3 = 0;
            while (true) {
                Rect rect = (Rect) ((Pair) arrayList.get(i3)).m150681e();
                boolean z3 = rect.m17499r() >= rect.m17490i();
                if (!z2 && !z3 && Math.max(fM17499r, rect.m17499r()) < Math.min(fM17490i, rect.m17490i())) {
                    arrayList.set(i3, new Pair(rect.m17504w(0.0f, fM17499r, Float.POSITIVE_INFINITY, fM17490i), ((Pair) arrayList.get(i3)).m150682f()));
                    ((List) ((Pair) arrayList.get(i3)).m150682f()).add(semanticsNode);
                    return true;
                }
                if (i3 != iP) {
                    i3++;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    private final int m20962Z(SemanticsNode node) {
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        return (unmergedConfig.m21733d(semanticsProperties.m21806d()) || !node.getUnmergedConfig().m21733d(semanticsProperties.m21798E())) ? this.accessibilityCursorPosition : TextRange.m22395n(((TextRange) node.getUnmergedConfig().m21736h(semanticsProperties.m21798E())).getPackedValue());
    }

    /* JADX INFO: renamed from: Z0 */
    private final List m20963Z0(boolean layoutIsRtl, List listToSort) {
        MutableIntObjectMap mutableIntObjectMapM2286c = IntObjectMapKt.m2286c();
        ArrayList arrayList = new ArrayList();
        int size = listToSort.size();
        for (int i3 = 0; i3 < size; i3++) {
            m20958X((SemanticsNode) listToSort.get(i3), arrayList, mutableIntObjectMapM2286c);
        }
        return m20957W0(layoutIsRtl, arrayList, mutableIntObjectMapM2286c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final IntObjectMap m20964a0() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = SemanticsUtils_androidKt.m21391b(this.view.getSemanticsOwner());
            if (m21012p0()) {
                m20955V0();
            }
        }
        return this.currentSemanticsNodes;
    }

    /* JADX INFO: renamed from: a1 */
    private final RectF m20965a1(SemanticsNode textNode, Rect bounds) {
        if (textNode == null) {
            return null;
        }
        Rect rectM17483B = bounds.m17483B(textNode.m21772s());
        Rect rectM21763i = textNode.m21763i();
        Rect rectM17505x = rectM17483B.m17507z(rectM21763i) ? rectM17483B.m17505x(rectM21763i) : null;
        if (rectM17505x == null) {
            return null;
        }
        long jMo19486z = this.view.mo19486z(OffsetKt.m17475a(rectM17505x.m17496o(), rectM17505x.m17499r()));
        long jMo19486z2 = this.view.mo19486z(OffsetKt.m17475a(rectM17505x.m17497p(), rectM17505x.m17490i()));
        return new RectF(Offset.m17462m(jMo19486z), Offset.m17463n(jMo19486z), Offset.m17462m(jMo19486z2), Offset.m17463n(jMo19486z2));
    }

    /* JADX INFO: renamed from: b1 */
    private final SpannableString m20966b1(AnnotatedString annotatedString) {
        return (SpannableString) m20969e1(AndroidAccessibilitySpannableString_androidKt.m23197b(annotatedString, this.view.getDensity(), this.view.getFontFamilyResolver(), this.urlSpanCache), DefaultOggSeeker.MATCH_BYTE_RANGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final void m20967c1(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, boolean z2) {
        androidComposeViewAccessibilityDelegateCompat.enabledServices = androidComposeViewAccessibilityDelegateCompat.accessibilityManager.getEnabledAccessibilityServiceList(-1);
    }

    /* JADX INFO: renamed from: d1 */
    private final boolean m20968d1(SemanticsNode node, int granularity, boolean forward, boolean extendSelection) {
        int iM20962Z;
        int i3;
        int id = node.getId();
        Integer num = this.previousTraversedNode;
        if (num == null || id != num.intValue()) {
            this.accessibilityCursorPosition = -1;
            this.previousTraversedNode = Integer.valueOf(node.getId());
        }
        String strM20975i0 = m20975i0(node);
        boolean z2 = false;
        if (strM20975i0 != null && strM20975i0.length() != 0) {
            AccessibilityIterators.TextSegmentIterator textSegmentIteratorM20976j0 = m20976j0(node, granularity);
            if (textSegmentIteratorM20976j0 == null) {
                return false;
            }
            int iM20960Y = m20960Y(node);
            if (iM20960Y == -1) {
                iM20960Y = forward ? 0 : strM20975i0.length();
            }
            int[] iArrMo20785a = forward ? textSegmentIteratorM20976j0.mo20785a(iM20960Y) : textSegmentIteratorM20976j0.mo20786b(iM20960Y);
            if (iArrMo20785a == null) {
                return false;
            }
            int i4 = iArrMo20785a[0];
            z2 = true;
            int i5 = iArrMo20785a[1];
            if (extendSelection && m20981o0(node)) {
                iM20962Z = m20962Z(node);
                if (iM20962Z == -1) {
                    iM20962Z = forward ? i4 : i5;
                }
                i3 = forward ? i5 : i4;
            } else {
                iM20962Z = forward ? i5 : i4;
                i3 = iM20962Z;
            }
            this.pendingTextTraversedEvent = new PendingTextTraversedEvent(node, forward ? 256 : 512, granularity, i4, i5, SystemClock.uptimeMillis());
            m20945P0(node, iM20962Z, i3, true);
        }
        return z2;
    }

    /* JADX INFO: renamed from: e1 */
    private final CharSequence m20969e1(CharSequence text, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (text == null || text.length() == 0 || text.length() <= size) {
            return text;
        }
        int i3 = size - 1;
        if (Character.isHighSurrogate(text.charAt(i3)) && Character.isLowSurrogate(text.charAt(size))) {
            size = i3;
        }
        CharSequence charSequenceSubSequence = text.subSequence(0, size);
        Intrinsics.m151742h(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    /* JADX INFO: renamed from: f0 */
    private final boolean m20970f0(SemanticsNode node) {
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.m21744a(unmergedConfig, semanticsProperties.m21800G());
        Role role = (Role) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21827y());
        boolean z2 = toggleableState != null;
        if (((Boolean) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21794A())) != null) {
            return role != null ? Role.m21690k(role.getValue(), Role.INSTANCE.m21700g()) : false ? z2 : true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: f1 */
    private final void m20971f1(int virtualViewId) {
        int i3 = this.hoveredVirtualViewId;
        if (i3 == virtualViewId) {
            return;
        }
        this.hoveredVirtualViewId = virtualViewId;
        m20935J0(this, virtualViewId, 128, null, null, 12, null);
        m20935J0(this, i3, 256, null, null, 12, null);
    }

    /* JADX INFO: renamed from: g0 */
    private final String m20972g0(SemanticsNode node) {
        int iM;
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        Object objM21744a = SemanticsConfigurationKt.m21744a(unmergedConfig, semanticsProperties.m21795B());
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21800G());
        Role role = (Role) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21827y());
        if (toggleableState != null) {
            int i3 = WhenMappings.f28872a[toggleableState.ordinal()];
            if (i3 == 1) {
                if ((role == null ? false : Role.m21690k(role.getValue(), Role.INSTANCE.m21699f())) && objM21744a == null) {
                    objM21744a = this.view.getContext().getResources().getString(R.string.f26007o);
                }
            } else if (i3 == 2) {
                if ((role == null ? false : Role.m21690k(role.getValue(), Role.INSTANCE.m21699f())) && objM21744a == null) {
                    objM21744a = this.view.getContext().getResources().getString(R.string.f26006n);
                }
            } else if (i3 == 3 && objM21744a == null) {
                objM21744a = this.view.getContext().getResources().getString(R.string.f25999g);
            }
        }
        Boolean bool = (Boolean) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21794A());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(role == null ? false : Role.m21690k(role.getValue(), Role.INSTANCE.m21700g())) && objM21744a == null) {
                objM21744a = zBooleanValue ? this.view.getContext().getResources().getString(R.string.f26004l) : this.view.getContext().getResources().getString(R.string.f26001i);
            }
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21826x());
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.m21679a()) {
                if (objM21744a == null) {
                    ClosedFloatingPointRange range = progressBarRangeInfo.getRange();
                    float current = ((((Number) range.getEndInclusive()).floatValue() - ((Number) range.getStart()).floatValue()) > 0.0f ? 1 : ((((Number) range.getEndInclusive()).floatValue() - ((Number) range.getStart()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (progressBarRangeInfo.getCurrent() - ((Number) range.getStart()).floatValue()) / (((Number) range.getEndInclusive()).floatValue() - ((Number) range.getStart()).floatValue());
                    if (current < 0.0f) {
                        current = 0.0f;
                    }
                    if (current > 1.0f) {
                        current = 1.0f;
                    }
                    if (current == 0.0f) {
                        iM = 0;
                    } else {
                        iM = 100;
                        if (!(current == 1.0f)) {
                            iM = RangesKt.m151912m(Math.round(current * 100), 1, 99);
                        }
                    }
                    objM21744a = this.view.getContext().getResources().getString(R.string.f26010r, Integer.valueOf(iM));
                }
            } else if (objM21744a == null) {
                objM21744a = this.view.getContext().getResources().getString(R.string.f25998f);
            }
        }
        if (node.getUnmergedConfig().m21733d(semanticsProperties.m21809g())) {
            objM21744a = m20951T(node);
        }
        return (String) objM21744a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009c A[LOOP:0: B:5:0x0024->B:28:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7 A[EDGE_INSN: B:54:0x00a7->B:29:0x00a7 BREAK  A[LOOP:0: B:5:0x0024->B:28:0x009c], SYNTHETIC] */
    /* JADX INFO: renamed from: g1 */
    private final void m20973g1() {
        SemanticsConfiguration unmergedConfig;
        MutableIntSet mutableIntSet = new MutableIntSet(0, 1, null);
        MutableIntSet mutableIntSet2 = this.paneDisplayed;
        int[] iArr = mutableIntSet2.elements;
        long[] jArr = mutableIntSet2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        long j3 = 128;
        long j4 = 255;
        char c3 = 7;
        long j5 = -9187201950435737472L;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j6 = jArr[i3];
                long[] jArr2 = jArr;
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                    jArr = jArr2;
                    j3 = 128;
                    j4 = 255;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j6 & j4) < j3) {
                            int i6 = iArr[(i3 << 3) + i5];
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) m20964a0().m2279c(i6);
                            SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getSemanticsNode() : null;
                            if (semanticsNode == null || !semanticsNode.getUnmergedConfig().m21733d(SemanticsProperties.f29582a.m21824v())) {
                                mutableIntSet.m2411f(i6);
                                SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) this.previousSemanticsNodes.m2279c(i6);
                                m20937K0(i6, 32, (semanticsNodeCopy == null || (unmergedConfig = semanticsNodeCopy.getUnmergedConfig()) == null) ? null : (String) SemanticsConfigurationKt.m21744a(unmergedConfig, SemanticsProperties.f29582a.m21824v()));
                            }
                        }
                        j6 >>= 8;
                        i5++;
                        j3 = 128;
                        j4 = 255;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                    jArr = jArr2;
                    j3 = 128;
                    j4 = 255;
                }
            }
        }
        this.paneDisplayed.m2416r(mutableIntSet);
        this.previousSemanticsNodes.m2397i();
        IntObjectMap intObjectMapM20964a0 = m20964a0();
        int[] iArr2 = intObjectMapM20964a0.keys;
        Object[] objArr = intObjectMapM20964a0.values;
        long[] jArr3 = intObjectMapM20964a0.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j7 = jArr3[i7];
                if ((((~j7) << c3) & j7 & j5) != j5) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((j7 & 255) < 128) {
                            int i10 = (i7 << 3) + i9;
                            int i11 = iArr2[i10];
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) objArr[i10];
                            SemanticsConfiguration unmergedConfig2 = semanticsNodeWithAdjustedBounds2.getSemanticsNode().getUnmergedConfig();
                            SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
                            if (unmergedConfig2.m21733d(semanticsProperties.m21824v()) && this.paneDisplayed.m2411f(i11)) {
                                m20937K0(i11, 16, (String) semanticsNodeWithAdjustedBounds2.getSemanticsNode().getUnmergedConfig().m21736h(semanticsProperties.m21824v()));
                            }
                            this.previousSemanticsNodes.m2401t(i11, new SemanticsNodeCopy(semanticsNodeWithAdjustedBounds2.getSemanticsNode(), m20964a0()));
                        }
                        j7 >>= 8;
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
                j5 = -9187201950435737472L;
            }
        }
        this.previousSemanticsRoot = new SemanticsNodeCopy(this.view.getSemanticsOwner().m21793a(), m20964a0());
    }

    /* JADX INFO: renamed from: h0 */
    private final AnnotatedString m20974h0(SemanticsNode node) {
        AnnotatedString annotatedStringM20977k0 = m20977k0(node.getUnmergedConfig());
        List list = (List) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), SemanticsProperties.f29582a.m21797D());
        return annotatedStringM20977k0 == null ? list != null ? (AnnotatedString) CollectionsKt.m151152w0(list) : null : annotatedStringM20977k0;
    }

    /* JADX INFO: renamed from: i0 */
    private final String m20975i0(SemanticsNode node) {
        AnnotatedString annotatedString;
        if (node == null) {
            return null;
        }
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (unmergedConfig.m21733d(semanticsProperties.m21806d())) {
            return ListUtilsKt.m23729e((List) node.getUnmergedConfig().m21736h(semanticsProperties.m21806d()), StringUtils.COMMA, null, null, 0, null, null, 62, null);
        }
        if (node.getUnmergedConfig().m21733d(semanticsProperties.m21809g())) {
            AnnotatedString annotatedStringM20977k0 = m20977k0(node.getUnmergedConfig());
            if (annotatedStringM20977k0 != null) {
                return annotatedStringM20977k0.getText();
            }
            return null;
        }
        List list = (List) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), semanticsProperties.m21797D());
        if (list == null || (annotatedString = (AnnotatedString) CollectionsKt.m151152w0(list)) == null) {
            return null;
        }
        return annotatedString.getText();
    }

    /* JADX INFO: renamed from: j0 */
    private final AccessibilityIterators.TextSegmentIterator m20976j0(SemanticsNode node, int granularity) {
        String strM20975i0;
        TextLayoutResult textLayoutResultM21394e;
        if (node == null || (strM20975i0 = m20975i0(node)) == null || strM20975i0.length() == 0) {
            return null;
        }
        if (granularity == 1) {
            AccessibilityIterators.CharacterTextSegmentIterator characterTextSegmentIteratorM20787a = AccessibilityIterators.CharacterTextSegmentIterator.INSTANCE.m20787a(this.view.getContext().getResources().getConfiguration().locale);
            characterTextSegmentIteratorM20787a.mo20780e(strM20975i0);
            return characterTextSegmentIteratorM20787a;
        }
        if (granularity == 2) {
            AccessibilityIterators.WordTextSegmentIterator wordTextSegmentIteratorM20809a = AccessibilityIterators.WordTextSegmentIterator.INSTANCE.m20809a(this.view.getContext().getResources().getConfiguration().locale);
            wordTextSegmentIteratorM20809a.mo20780e(strM20975i0);
            return wordTextSegmentIteratorM20809a;
        }
        if (granularity != 4) {
            if (granularity == 8) {
                AccessibilityIterators.ParagraphTextSegmentIterator paragraphTextSegmentIteratorM20802a = AccessibilityIterators.ParagraphTextSegmentIterator.INSTANCE.m20802a();
                paragraphTextSegmentIteratorM20802a.mo20780e(strM20975i0);
                return paragraphTextSegmentIteratorM20802a;
            }
            if (granularity != 16) {
                return null;
            }
        }
        if (!node.getUnmergedConfig().m21733d(SemanticsActions.f29525a.m21713i()) || (textLayoutResultM21394e = SemanticsUtils_androidKt.m21394e(node.getUnmergedConfig())) == null) {
            return null;
        }
        if (granularity == 4) {
            AccessibilityIterators.LineTextSegmentIterator lineTextSegmentIteratorM20792a = AccessibilityIterators.LineTextSegmentIterator.INSTANCE.m20792a();
            lineTextSegmentIteratorM20792a.m20791j(strM20975i0, textLayoutResultM21394e);
            return lineTextSegmentIteratorM20792a;
        }
        AccessibilityIterators.PageTextSegmentIterator pageTextSegmentIteratorM20797a = AccessibilityIterators.PageTextSegmentIterator.INSTANCE.m20797a();
        pageTextSegmentIteratorM20797a.m20796j(strM20975i0, textLayoutResultM21394e, node);
        return pageTextSegmentIteratorM20797a;
    }

    /* JADX INFO: renamed from: k0 */
    private final AnnotatedString m20977k0(SemanticsConfiguration semanticsConfiguration) {
        return (AnnotatedString) SemanticsConfigurationKt.m21744a(semanticsConfiguration, SemanticsProperties.f29582a.m21809g());
    }

    /* JADX INFO: renamed from: n0 */
    private final boolean m20979n0(int virtualViewId) {
        return this.focusedVirtualViewId == virtualViewId;
    }

    /* JADX INFO: renamed from: o0 */
    private final boolean m20981o0(SemanticsNode node) {
        SemanticsConfiguration unmergedConfig = node.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        return !unmergedConfig.m21733d(semanticsProperties.m21806d()) && node.getUnmergedConfig().m21733d(semanticsProperties.m21809g());
    }

    /* JADX INFO: renamed from: q0 */
    private final boolean m20984q0(SemanticsNode node) {
        List list = (List) SemanticsConfigurationKt.m21744a(node.getUnmergedConfig(), SemanticsProperties.f29582a.m21806d());
        boolean z2 = ((list != null ? (String) CollectionsKt.m151152w0(list) : null) == null && m20974h0(node) == null && m20972g0(node) == null && !m20970f0(node)) ? false : true;
        if (node.getUnmergedConfig().getIsMergingSemanticsOfDescendants()) {
            return true;
        }
        return node.m21758A() && z2;
    }

    /* JADX INFO: renamed from: r0 */
    private final boolean m20986r0() {
        return this.accessibilityForceEnabledForTesting || (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final void m20988s0(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo147629A(Unit.f175455a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01a7 -> B:91:0x01a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:91:0x01a8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: v0 */
    public final boolean m20992v0(int r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p005ui.platform.AndroidComposeViewAccessibilityDelegateCompat.m20992v0(int, int, android.os.Bundle):boolean");
    }

    /* JADX INFO: renamed from: w0 */
    private static final boolean m20994w0(ScrollAxisRange scrollAxisRange, float f3) {
        return (f3 < 0.0f && ((Number) scrollAxisRange.getValue().invoke()).floatValue() > 0.0f) || (f3 > 0.0f && ((Number) scrollAxisRange.getValue().invoke()).floatValue() < ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue());
    }

    /* JADX INFO: renamed from: x0 */
    private static final float m20996x0(float f3, float f4) {
        if (Math.signum(f3) == Math.signum(f4)) {
            return Math.abs(f3) < Math.abs(f4) ? f3 : f4;
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x034a  */
    /* JADX INFO: renamed from: y0 */
    private final void m20998y0(int virtualViewId, AccessibilityNodeInfoCompat info, SemanticsNode semanticsNode) {
        View viewM21396g;
        boolean z2;
        boolean zBooleanValue;
        info.m28383p0("android.view.View");
        SemanticsConfiguration unmergedConfig = semanticsNode.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (unmergedConfig.m21733d(semanticsProperties.m21809g())) {
            info.m28383p0("android.widget.EditText");
        }
        if (semanticsNode.getUnmergedConfig().m21733d(semanticsProperties.m21797D())) {
            info.m28383p0("android.widget.TextView");
        }
        Role role = (Role) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21827y());
        if (role != null) {
            role.getValue();
            if (semanticsNode.getIsFake() || semanticsNode.m21773t().isEmpty()) {
                Role.Companion companion = Role.INSTANCE;
                if (Role.m21690k(role.getValue(), companion.m21700g())) {
                    info.m28335P0(this.view.getContext().getResources().getString(R.string.f26009q));
                } else if (Role.m21690k(role.getValue(), companion.m21699f())) {
                    info.m28335P0(this.view.getContext().getResources().getString(R.string.f26008p));
                } else {
                    String strM21397h = SemanticsUtils_androidKt.m21397h(role.getValue());
                    if (!Role.m21690k(role.getValue(), companion.m21697d()) || semanticsNode.m21758A() || semanticsNode.getUnmergedConfig().getIsMergingSemanticsOfDescendants()) {
                        info.m28383p0(strM21397h);
                    }
                }
            }
            Unit unit = Unit.f175455a;
        }
        if (semanticsNode.getUnmergedConfig().m21733d(SemanticsActions.f29525a.m21729y())) {
            info.m28383p0("android.widget.EditText");
        }
        if (semanticsNode.getUnmergedConfig().m21733d(semanticsProperties.m21797D())) {
            info.m28383p0("android.widget.TextView");
        }
        info.m28323J0(this.view.getContext().getPackageName());
        info.m28313D0(SemanticsUtils_androidKt.m21395f(semanticsNode));
        List listM21773t = semanticsNode.m21773t();
        int size = listM21773t.size();
        for (int i3 = 0; i3 < size; i3++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) listM21773t.get(i3);
            if (m20964a0().m2277a(semanticsNode2.getId())) {
                AndroidViewHolder androidViewHolder = this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(semanticsNode2.getLayoutNode());
                if (semanticsNode2.getId() != -1) {
                    if (androidViewHolder != null) {
                        info.m28360c(androidViewHolder);
                    } else {
                        info.m28362d(this.view, semanticsNode2.getId());
                    }
                }
            }
        }
        if (virtualViewId == this.focusedVirtualViewId) {
            info.m28370h0(true);
            info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36137l);
        } else {
            info.m28370h0(false);
            info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36136k);
        }
        m20954U0(semanticsNode, info);
        m20947Q0(semanticsNode, info);
        m20952T0(semanticsNode, info);
        m20949R0(semanticsNode, info);
        SemanticsConfiguration unmergedConfig2 = semanticsNode.getUnmergedConfig();
        SemanticsProperties semanticsProperties2 = SemanticsProperties.f29582a;
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.m21744a(unmergedConfig2, semanticsProperties2.m21800G());
        if (toggleableState != null) {
            if (toggleableState == ToggleableState.On) {
                info.m28381o0(true);
            } else if (toggleableState == ToggleableState.Off) {
                info.m28381o0(false);
            }
            Unit unit2 = Unit.f175455a;
        }
        Boolean bool = (Boolean) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties2.m21794A());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (role == null ? false : Role.m21690k(role.getValue(), Role.INSTANCE.m21700g())) {
                info.m28341S0(zBooleanValue2);
            } else {
                info.m28381o0(zBooleanValue2);
            }
            Unit unit3 = Unit.f175455a;
        }
        if (!semanticsNode.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || semanticsNode.m21773t().isEmpty()) {
            List list = (List) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties2.m21806d());
            info.m28390t0(list != null ? (String) CollectionsKt.m151152w0(list) : null);
        }
        String str = (String) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties2.m21796C());
        if (str != null) {
            SemanticsNode semanticsNodeM21771r = semanticsNode;
            while (true) {
                if (semanticsNodeM21771r == null) {
                    zBooleanValue = false;
                    break;
                }
                SemanticsConfiguration unmergedConfig3 = semanticsNodeM21771r.getUnmergedConfig();
                SemanticsPropertiesAndroid semanticsPropertiesAndroid = SemanticsPropertiesAndroid.f29619a;
                if (unmergedConfig3.m21733d(semanticsPropertiesAndroid.m21840a())) {
                    zBooleanValue = ((Boolean) semanticsNodeM21771r.getUnmergedConfig().m21736h(semanticsPropertiesAndroid.m21840a())).booleanValue();
                    break;
                }
                semanticsNodeM21771r = semanticsNodeM21771r.m21771r();
            }
            if (zBooleanValue) {
                info.m28364d1(str);
            }
        }
        SemanticsConfiguration unmergedConfig4 = semanticsNode.getUnmergedConfig();
        SemanticsProperties semanticsProperties3 = SemanticsProperties.f29582a;
        if (((Unit) SemanticsConfigurationKt.m21744a(unmergedConfig4, semanticsProperties3.m21812j())) != null) {
            info.m28309B0(true);
            Unit unit4 = Unit.f175455a;
        }
        info.m28331N0(semanticsNode.getUnmergedConfig().m21733d(semanticsProperties3.m21825w()));
        info.m28396w0(semanticsNode.getUnmergedConfig().m21733d(semanticsProperties3.m21818p()));
        Integer num = (Integer) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21823u());
        info.m28319H0(num != null ? num.intValue() : -1);
        info.m28398x0(AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode));
        info.m28401z0(semanticsNode.getUnmergedConfig().m21733d(semanticsProperties3.m21811i()));
        if (info.m28334P()) {
            info.m28307A0(((Boolean) semanticsNode.getUnmergedConfig().m21736h(semanticsProperties3.m21811i())).booleanValue());
            if (info.m28336Q()) {
                info.m28356a(2);
            } else {
                info.m28356a(1);
            }
        }
        info.m28366e1(AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21049m(semanticsNode));
        LiveRegionMode liveRegionMode = (LiveRegionMode) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21822t());
        if (liveRegionMode != null) {
            int value = liveRegionMode.getValue();
            LiveRegionMode.Companion companion2 = LiveRegionMode.INSTANCE;
            info.m28317F0((LiveRegionMode.m21669f(value, companion2.m21674b()) || !LiveRegionMode.m21669f(value, companion2.m21673a())) ? 1 : 2);
            Unit unit5 = Unit.f175455a;
        }
        info.m28385q0(false);
        SemanticsConfiguration unmergedConfig5 = semanticsNode.getUnmergedConfig();
        SemanticsActions semanticsActions = SemanticsActions.f29525a;
        AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(unmergedConfig5, semanticsActions.m21715k());
        if (accessibilityAction != null) {
            boolean zM151739e = Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21794A()), Boolean.TRUE);
            Role.Companion companion3 = Role.INSTANCE;
            if (role == null ? false : Role.m21690k(role.getValue(), companion3.m21700g())) {
                z2 = true;
            } else if (role == null ? false : Role.m21690k(role.getValue(), companion3.m21698e())) {
                z2 = true;
            } else {
                z2 = false;
            }
            info.m28385q0(!z2 || (z2 && !zM151739e));
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode) && info.m28328M()) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, accessibilityAction.getLabel()));
            }
            Unit unit6 = Unit.f175455a;
        }
        info.m28318G0(false);
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21717m());
        if (accessibilityAction2 != null) {
            info.m28318G0(true);
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(32, accessibilityAction2.getLabel()));
            }
            Unit unit7 = Unit.f175455a;
        }
        AccessibilityAction accessibilityAction3 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21707c());
        if (accessibilityAction3 != null) {
            info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(Http2.INITIAL_MAX_FRAME_SIZE, accessibilityAction3.getLabel()));
            Unit unit8 = Unit.f175455a;
        }
        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
            AccessibilityAction accessibilityAction4 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21729y());
            if (accessibilityAction4 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(2097152, accessibilityAction4.getLabel()));
                Unit unit9 = Unit.f175455a;
            }
            AccessibilityAction accessibilityAction5 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21716l());
            if (accessibilityAction5 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionImeEnter, accessibilityAction5.getLabel()));
                Unit unit10 = Unit.f175455a;
            }
            AccessibilityAction accessibilityAction6 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21709e());
            if (accessibilityAction6 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(65536, accessibilityAction6.getLabel()));
                Unit unit11 = Unit.f175455a;
            }
            AccessibilityAction accessibilityAction7 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21722r());
            if (accessibilityAction7 != null) {
                if (info.m28336Q() && this.view.getClipboardManager().mo20813c()) {
                    info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(32768, accessibilityAction7.getLabel()));
                }
                Unit unit12 = Unit.f175455a;
            }
        }
        String strM20975i0 = m20975i0(semanticsNode);
        if (!(strM20975i0 == null || strM20975i0.length() == 0)) {
            info.m28353Y0(m20962Z(semanticsNode), m20960Y(semanticsNode));
            AccessibilityAction accessibilityAction8 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21728x());
            info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(131072, accessibilityAction8 != null ? accessibilityAction8.getLabel() : null));
            info.m28356a(256);
            info.m28356a(512);
            info.m28321I0(11);
            List list2 = (List) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21806d());
            if ((list2 == null || list2.isEmpty()) && semanticsNode.getUnmergedConfig().m21733d(semanticsActions.m21713i()) && !AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21046j(semanticsNode)) {
                info.m28321I0(info.m28397x() | 20);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("androidx.compose.ui.semantics.id");
            CharSequence charSequenceM28310C = info.m28310C();
            if (!(charSequenceM28310C == null || charSequenceM28310C.length() == 0) && semanticsNode.getUnmergedConfig().m21733d(semanticsActions.m21713i())) {
                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
            }
            if (semanticsNode.getUnmergedConfig().m21733d(semanticsProperties3.m21796C())) {
                arrayList.add("androidx.compose.ui.semantics.testTag");
            }
            info.m28372i0(arrayList);
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21826x());
        if (progressBarRangeInfo != null) {
            if (semanticsNode.getUnmergedConfig().m21733d(semanticsActions.m21727w())) {
                info.m28383p0("android.widget.SeekBar");
            } else {
                info.m28383p0("android.widget.ProgressBar");
            }
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.m21679a()) {
                info.m28333O0(AccessibilityNodeInfoCompat.RangeInfoCompat.m28435a(1, ((Number) progressBarRangeInfo.getRange().getStart()).floatValue(), ((Number) progressBarRangeInfo.getRange().getEndInclusive()).floatValue(), progressBarRangeInfo.getCurrent()));
            }
            if (semanticsNode.getUnmergedConfig().m21733d(semanticsActions.m21727w()) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
                if (progressBarRangeInfo.getCurrent() < RangesKt.m151902c(((Number) progressBarRangeInfo.getRange().getEndInclusive()).floatValue(), ((Number) progressBarRangeInfo.getRange().getStart()).floatValue())) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
                }
                if (progressBarRangeInfo.getCurrent() > RangesKt.m151906g(((Number) progressBarRangeInfo.getRange().getStart()).floatValue(), ((Number) progressBarRangeInfo.getRange().getEndInclusive()).floatValue())) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                }
            }
        }
        if (i4 >= 24) {
            Api24Impl.m21015a(info, semanticsNode);
        }
        CollectionInfo_androidKt.m21484d(semanticsNode, info);
        CollectionInfo_androidKt.m21485e(semanticsNode, info);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21813k());
        AccessibilityAction accessibilityAction9 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21724t());
        if (scrollAxisRange != null && accessibilityAction9 != null) {
            if (!CollectionInfo_androidKt.m21482b(semanticsNode)) {
                info.m28383p0("android.widget.HorizontalScrollView");
            }
            if (((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() > 0.0f) {
                info.m28339R0(true);
            }
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
                if (m20917A0(scrollAxisRange)) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
                    info.m28358b(!AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21048l(semanticsNode) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36113F : AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36111D);
                }
                if (m21000z0(scrollAxisRange)) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                    info.m28358b(!AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21048l(semanticsNode) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36111D : AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36113F);
                }
            }
        }
        ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21802I());
        if (scrollAxisRange2 != null && accessibilityAction9 != null) {
            if (!CollectionInfo_androidKt.m21482b(semanticsNode)) {
                info.m28383p0("android.widget.ScrollView");
            }
            if (((Number) scrollAxisRange2.getMaxValue().invoke()).floatValue() > 0.0f) {
                info.m28339R0(true);
            }
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
                if (m20917A0(scrollAxisRange2)) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36112E);
                }
                if (m21000z0(scrollAxisRange2)) {
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                    info.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36110C);
                }
            }
        }
        if (i4 >= 29) {
            Api29Impl.m21016a(info, semanticsNode);
        }
        info.m28325K0((CharSequence) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties3.m21824v()));
        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21045i(semanticsNode)) {
            AccessibilityAction accessibilityAction10 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21711g());
            if (accessibilityAction10 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(262144, accessibilityAction10.getLabel()));
                Unit unit13 = Unit.f175455a;
            }
            AccessibilityAction accessibilityAction11 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21706b());
            if (accessibilityAction11 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(524288, accessibilityAction11.getLabel()));
                Unit unit14 = Unit.f175455a;
            }
            AccessibilityAction accessibilityAction12 = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsActions.m21710f());
            if (accessibilityAction12 != null) {
                info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, accessibilityAction12.getLabel()));
                Unit unit15 = Unit.f175455a;
            }
            if (semanticsNode.getUnmergedConfig().m21733d(semanticsActions.m21708d())) {
                List list3 = (List) semanticsNode.getUnmergedConfig().m21736h(semanticsActions.m21708d());
                int size2 = list3.size();
                IntList intList = f28821Q;
                if (size2 >= intList.get_size()) {
                    throw new IllegalStateException("Can't have more than " + intList.get_size() + " custom actions for one widget");
                }
                SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0, 1, null);
                MutableObjectIntMap mutableObjectIntMapM2566b = ObjectIntMapKt.m2566b();
                if (this.labelToActionId.m2637d(virtualViewId)) {
                    MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) this.labelToActionId.m2638e(virtualViewId);
                    MutableIntList mutableIntList = new MutableIntList(0, 1, null);
                    int[] iArr = intList.content;
                    int i5 = intList._size;
                    for (int i6 = 0; i6 < i5; i6++) {
                        mutableIntList.m2378i(iArr[i6]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = list3.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        CustomAccessibilityAction customAccessibilityAction = (CustomAccessibilityAction) list3.get(i7);
                        Intrinsics.m151741g(mutableObjectIntMap);
                        if (mutableObjectIntMap.m2557a(customAccessibilityAction.getLabel())) {
                            int iM2559c = mutableObjectIntMap.m2559c(customAccessibilityAction.getLabel());
                            sparseArrayCompat.m2645o(iM2559c, customAccessibilityAction.getLabel());
                            mutableObjectIntMapM2566b.m2477s(customAccessibilityAction.getLabel(), iM2559c);
                            mutableIntList.m2382m(iM2559c);
                            info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iM2559c, customAccessibilityAction.getLabel()));
                        } else {
                            arrayList2.add(customAccessibilityAction);
                        }
                    }
                    int size4 = arrayList2.size();
                    for (int i8 = 0; i8 < size4; i8++) {
                        CustomAccessibilityAction customAccessibilityAction2 = (CustomAccessibilityAction) arrayList2.get(i8);
                        int iM2263a = mutableIntList.m2263a(i8);
                        sparseArrayCompat.m2645o(iM2263a, customAccessibilityAction2.getLabel());
                        mutableObjectIntMapM2566b.m2477s(customAccessibilityAction2.getLabel(), iM2263a);
                        info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iM2263a, customAccessibilityAction2.getLabel()));
                    }
                } else {
                    int size5 = list3.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        CustomAccessibilityAction customAccessibilityAction3 = (CustomAccessibilityAction) list3.get(i9);
                        int iM2263a2 = f28821Q.m2263a(i9);
                        sparseArrayCompat.m2645o(iM2263a2, customAccessibilityAction3.getLabel());
                        mutableObjectIntMapM2566b.m2477s(customAccessibilityAction3.getLabel(), iM2263a2);
                        info.m28358b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iM2263a2, customAccessibilityAction3.getLabel()));
                    }
                }
                this.actionIdToLabel.m2645o(virtualViewId, sparseArrayCompat);
                this.labelToActionId.m2645o(virtualViewId, mutableObjectIntMapM2566b);
            }
        }
        info.m28337Q0(m20984q0(semanticsNode));
        int iM2250e = this.idToBeforeMap.m2250e(virtualViewId, -1);
        if (iM2250e != -1) {
            View viewM21396g2 = SemanticsUtils_androidKt.m21396g(this.view.getAndroidViewsHandler$ui_release(), iM2250e);
            if (viewM21396g2 != null) {
                info.m28359b1(viewM21396g2);
            } else {
                info.m28361c1(this.view, iM2250e);
            }
            m20936K(virtualViewId, info, this.ExtraDataTestTraversalBeforeVal, null);
        }
        int iM2250e2 = this.idToAfterMap.m2250e(virtualViewId, -1);
        if (iM2250e2 == -1 || (viewM21396g = SemanticsUtils_androidKt.m21396g(this.view.getAndroidViewsHandler$ui_release(), iM2250e2)) == null) {
            return;
        }
        info.m28355Z0(viewM21396g);
        m20936K(virtualViewId, info, this.ExtraDataTestTraversalAfterVal, null);
    }

    /* JADX INFO: renamed from: z0 */
    private static final boolean m21000z0(ScrollAxisRange scrollAxisRange) {
        return (((Number) scrollAxisRange.getValue().invoke()).floatValue() > 0.0f && !scrollAxisRange.getReverseScrolling()) || (((Number) scrollAxisRange.getValue().invoke()).floatValue() < ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() && scrollAxisRange.getReverseScrolling());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[Catch: all -> 0x003a, LOOP:0: B:34:0x008f->B:35:0x0091, LOOP_END, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0086 -> B:42:0x00d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cf -> B:42:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: M */
    public final java.lang.Object m21001M(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p005ui.platform.AndroidComposeViewAccessibilityDelegateCompat.m21001M(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: N */
    public final boolean m21002N(boolean vertical, int direction, long position) {
        if (Intrinsics.m151739e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return m20942O(m20964a0(), vertical, direction, position);
        }
        return false;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m21003S0(long j3) {
        this.SendRecurringAccessibilityEventsIntervalMillis = j3;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m21004V(MotionEvent event) {
        if (!m20986r0()) {
            return false;
        }
        int action = event.getAction();
        if (action == 7 || action == 9) {
            int iM21011m0 = m21011m0(event.getX(), event.getY());
            boolean zDispatchGenericMotionEvent = this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
            m20971f1(iM21011m0);
            if (iM21011m0 == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.hoveredVirtualViewId == Integer.MIN_VALUE) {
            return this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
        }
        m20971f1(Integer.MIN_VALUE);
        return true;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: b */
    public AccessibilityNodeProviderCompat mo21005b(View host) {
        return this.nodeProvider;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final String getExtraDataTestTraversalAfterVal() {
        return this.ExtraDataTestTraversalAfterVal;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final String getExtraDataTestTraversalBeforeVal() {
        return this.ExtraDataTestTraversalBeforeVal;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final MutableIntIntMap getIdToAfterMap() {
        return this.idToAfterMap;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final MutableIntIntMap getIdToBeforeMap() {
        return this.idToBeforeMap;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m21011m0(float x2, float y2) {
        NodeChain nodes;
        AbstractC1643d.m20759c(this.view, false, 1, null);
        HitTestResult hitTestResult = new HitTestResult();
        this.view.getRoot().m20142A0(OffsetKt.m17475a(x2, y2), hitTestResult, (12 & 4) != 0, (12 & 8) != 0);
        Modifier.Node node = (Modifier.Node) CollectionsKt.m151095I0(hitTestResult);
        LayoutNode layoutNodeM19996m = node != null ? DelegatableNodeKt.m19996m(node) : null;
        if (layoutNodeM19996m != null && (nodes = layoutNodeM19996m.getNodes()) != null && nodes.m20520q(NodeKind.m20631a(8)) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.m21049m(SemanticsNodeKt.m21784a(layoutNodeM19996m, false)) && this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(layoutNodeM19996m) == null) {
            return m20927F0(layoutNodeM19996m.getSemanticsId());
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m21012p0() {
        return this.accessibilityForceEnabledForTesting || (this.accessibilityManager.isEnabled() && !this.enabledServices.isEmpty());
    }

    /* JADX INFO: renamed from: t0 */
    public final void m21013t0(LayoutNode layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (m21012p0()) {
            m20988s0(layoutNode);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m21014u0() {
        this.currentSemanticsNodesInvalidated = true;
        if (!m21012p0() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.semanticsChangeChecker);
    }
}
