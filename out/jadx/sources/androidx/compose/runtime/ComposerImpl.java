package androidx.compose.runtime;

import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.collection.IntMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.PersistentCompositionLocalMapKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.ListUtilsKt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.json.C13467f5;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0002 \u0002\b\u0000\u0018\u00002\u00020\u0001:\u0004ã\u0002ä\u0002BI\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0014J\u0019\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020'2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020'2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020'H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u0010\u0014J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u0010\u0014J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\u0014J!\u0010:\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b:\u0010;J6\u0010?\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010<\u001a\u0004\u0018\u00010\u001b2\u0006\u0010>\u001a\u00020=2\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J!\u0010C\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\b\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u000207H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00122\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0012H\u0002¢\u0006\u0004\bK\u0010\u0014J\u0017\u0010M\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u0017H\u0002¢\u0006\u0004\bP\u0010QJ/\u0010U\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bW\u0010NJ\u0017\u0010X\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bX\u0010NJ\u001f\u0010Z\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0002¢\u0006\u0004\bZ\u0010QJ\u000f\u0010[\u001a\u00020\u0012H\u0002¢\u0006\u0004\b[\u0010\u0014J'\u0010_\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u0017H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u0017H\u0002¢\u0006\u0004\bb\u0010QJ/\u0010e\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010c\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u00172\u0006\u0010d\u001a\u00020\u0017H\u0002¢\u0006\u0004\be\u0010VJ\u001b\u0010g\u001a\u00020\u0017*\u00020f2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u0012H\u0002¢\u0006\u0004\bi\u0010\u0014J\u000f\u0010j\u001a\u00020\u0012H\u0002¢\u0006\u0004\bj\u0010\u0014J9\u0010p\u001a\u00020\u00122\u000e\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0k2\u0006\u0010m\u001a\u00020'2\b\u0010n\u001a\u0004\u0018\u00010\u001b2\u0006\u0010o\u001a\u000207H\u0002¢\u0006\u0004\bp\u0010qJ+\u0010v\u001a\u00020\u00122\u001a\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020t\u0012\u0006\u0012\u0004\u0018\u00010t0s0rH\u0002¢\u0006\u0004\bv\u0010wJf\u0010\u007f\u001a\u00028\u0000\"\u0004\b\u0000\u0010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00172\u001c\b\u0002\u0010|\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020{\u0012\u0006\u0012\u0004\u0018\u00010\u001b0s0r2\f\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J>\u0010\u0084\u0001\u001a\u00020\u00122\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u00012\u0014\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010}¢\u0006\u0003\b\u0083\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J \u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001b*\u00020f2\u0006\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0014J\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0014J\u001b\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u008a\u0001\u001a\u00020$H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u008d\u0001\u0010\u0014J\u001a\u0010\u008f\u0001\u001a\u00020\u00122\u0007\u0010\u008e\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u001aJ\u0011\u0010\u0090\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u0014J\u0011\u0010\u0091\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u0014J\u0011\u0010\u0092\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0014J\u0019\u0010\u0093\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u001aJ\u0011\u0010\u0094\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0094\u0001\u0010\u0014J\u0019\u0010\u0095\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0005\b\u0095\u0001\u0010\u001aJ\u0011\u0010\u0096\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0096\u0001\u0010\u0014J\u0011\u0010\u0097\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0097\u0001\u0010\u0014J\u0011\u0010\u0098\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0098\u0001\u0010\u0014J#\u0010\u0099\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0005\b\u0099\u0001\u0010\u001eJ\u0011\u0010\u009a\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u009a\u0001\u0010\u0014J\u0011\u0010\u009b\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009b\u0001\u0010\u0014J\u0011\u0010\u009c\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0014J\u0011\u0010\u009d\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009d\u0001\u0010\u0014J\u0011\u0010\u009e\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009e\u0001\u0010\u0014J\u0011\u0010\u009f\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0014J\u0011\u0010 \u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b \u0001\u0010\u0014J&\u0010x\u001a\u00020\u0012\"\u0005\b\u0000\u0010¡\u00012\r\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000}H\u0016¢\u0006\u0005\bx\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0014J\u0011\u0010¥\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¥\u0001\u0010\u0014J#\u0010¦\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0005\b¦\u0001\u0010\u001eJ\u0011\u0010§\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b§\u0001\u0010\u0014J\u000f\u0010¨\u0001\u001a\u00020\u0012¢\u0006\u0005\b¨\u0001\u0010\u0014J\u000f\u0010©\u0001\u001a\u00020\u0012¢\u0006\u0005\b©\u0001\u0010\u0014JI\u0010¬\u0001\u001a\u00020\u0012\"\u0005\b\u0000\u0010\u0094\u0001\"\u0005\b\u0001\u0010¡\u00012\u0006\u0010!\u001a\u00028\u00002\u001f\u0010~\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120ª\u0001¢\u0006\u0003\b«\u0001H\u0016¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0014\u0010®\u0001\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0014\u0010°\u0001\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0006\b°\u0001\u0010¯\u0001J\u001c\u0010±\u0001\u001a\u0002072\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001c\u0010³\u0001\u001a\u0002072\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\b³\u0001\u0010²\u0001J\u001b\u0010µ\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030´\u0001H\u0017¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001a\u0010·\u0001\u001a\u0002072\u0006\u0010!\u001a\u000207H\u0017¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001b\u0010º\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030¹\u0001H\u0017¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001b\u0010½\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030¼\u0001H\u0017¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001a\u0010¿\u0001\u001a\u0002072\u0006\u0010!\u001a\u00020\u0017H\u0017¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001b\u0010Á\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0005\bÁ\u0001\u0010#J\u001b\u0010Â\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0005\bÂ\u0001\u0010#J!\u0010Ä\u0001\u001a\u00020\u00122\r\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120}H\u0016¢\u0006\u0006\bÄ\u0001\u0010£\u0001J\u001f\u0010Æ\u0001\u001a\u00020\u00122\u000b\u0010!\u001a\u0007\u0012\u0002\b\u00030Å\u0001H\u0017¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0011\u0010È\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÈ\u0001\u0010\u0014J)\u0010Ë\u0001\u001a\u00020\u00122\u0015\u0010Ê\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030Å\u00010É\u0001H\u0017¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÍ\u0001\u0010\u0014J(\u0010Ï\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010¡\u00012\r\u0010\u0018\u001a\t\u0012\u0004\u0012\u00028\u00000Î\u0001H\u0017¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0012\u0010Ñ\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J&\u0010Õ\u0001\u001a\u0002072\u0007\u0010Ó\u0001\u001a\u00020{2\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u0011\u0010×\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b×\u0001\u0010\u0014J\u0011\u0010Ø\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bØ\u0001\u0010\u0014J\u001a\u0010Ú\u0001\u001a\u00020\u00122\u0007\u0010Ù\u0001\u001a\u000207H\u0017¢\u0006\u0005\bÚ\u0001\u0010JJ\u001a\u0010Û\u0001\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0015\u0010Þ\u0001\u001a\u0005\u0018\u00010Ý\u0001H\u0017¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J(\u0010à\u0001\u001a\u00020\u00122\n\u0010!\u001a\u0006\u0012\u0002\b\u00030k2\b\u0010n\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\bà\u0001\u0010á\u0001J-\u0010â\u0001\u001a\u00020\u00122\u001a\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020t\u0012\u0006\u0012\u0004\u0018\u00010t0s0rH\u0017¢\u0006\u0005\bâ\u0001\u0010wJ<\u0010ã\u0001\u001a\u00020\u00122\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u00012\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u00120}¢\u0006\u0003\b\u0083\u0001H\u0000¢\u0006\u0006\bã\u0001\u0010\u0085\u0001J \u0010ä\u0001\u001a\u00020\u00122\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00120}H\u0000¢\u0006\u0006\bä\u0001\u0010£\u0001J(\u0010å\u0001\u001a\u0002072\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u0001H\u0000¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u0014\u0010ç\u0001\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0006\bç\u0001\u0010¯\u0001J\u001b\u0010è\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0005\bè\u0001\u0010#J\u001c\u0010ê\u0001\u001a\u00020\u00122\b\u0010Ó\u0001\u001a\u00030é\u0001H\u0016¢\u0006\u0006\bê\u0001\u0010ë\u0001R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010ð\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010ó\u0001R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010ô\u0001R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010ô\u0001R\u001e\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001R \u0010ú\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010A0ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010ù\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010û\u0001R\u0019\u0010þ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010ý\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ý\u0001R\u0018\u0010c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ý\u0001R\u0018\u0010\u0083\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0082\u0002R\u001c\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u0085\u0002R\u001c\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0087\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0088\u0002R\u0019\u0010\u008b\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u008a\u0002R\u0019\u0010\u008c\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010\u008a\u0002R\u0019\u0010\u008d\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u008a\u0002R\u001e\u0010|\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0090\u0002R\u0018\u0010\u0091\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010\u0082\u0002R\u0019\u0010\u0093\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0092\u0002R\"\u0010\u0096\u0002\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0095\u0002R\u0019\u0010\u0098\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u008a\u0002R\u0018\u0010\u0099\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010\u0082\u0002R\u0019\u0010\u009a\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010\u008a\u0002R\u0019\u0010\u009b\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ý\u0001R\u0019\u0010\u009c\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010ý\u0001R\u0019\u0010\u009d\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010ý\u0001R\u0019\u0010\u009f\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u008a\u0002R\u0018\u0010¢\u0002\u001a\u00030 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010¡\u0002R\u001e\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020{0ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010ù\u0001R*\u0010§\u0002\u001a\u0002072\u0007\u0010¤\u0002\u001a\u0002078\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bà\u0001\u0010\u008a\u0002\u001a\u0006\b¥\u0002\u0010¦\u0002R*\u0010©\u0002\u001a\u0002072\u0007\u0010¤\u0002\u001a\u0002078\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u008a\u0002\u001a\u0006\b¨\u0002\u0010¦\u0002R)\u0010¯\u0002\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bý\u0001\u0010ª\u0002\u001a\u0006\b«\u0002\u0010¬\u0002\"\u0006\b\u00ad\u0002\u0010®\u0002R)\u0010´\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010ò\u0001\u001a\u0006\b°\u0002\u0010±\u0002\"\u0006\b²\u0002\u0010³\u0002R\u001a\u0010·\u0002\u001a\u00030µ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010¶\u0002R\u0019\u0010¸\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010\u008a\u0002R\u001b\u0010º\u0002\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010\u0092\u0002R+\u0010¿\u0002\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010ô\u0001\u001a\u0006\b»\u0002\u0010¼\u0002\"\u0006\b½\u0002\u0010¾\u0002R\u0018\u0010Â\u0002\u001a\u00030À\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010Á\u0002R\u0019\u0010Ä\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010Ã\u0002R\u001a\u0010Ç\u0002\u001a\u00030Å\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Æ\u0002R/\u0010F\u001a\u0002072\u0007\u0010¤\u0002\u001a\u0002078\u0016@RX\u0097\u000e¢\u0006\u0016\n\u0005\bx\u0010\u008a\u0002\u0012\u0005\bÈ\u0002\u0010\u0014\u001a\u0006\b\u0097\u0002\u0010¦\u0002R1\u0010Ë\u0002\u001a\u00020\u00172\u0007\u0010¤\u0002\u001a\u00020\u00178\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010ý\u0001\u0012\u0005\bÊ\u0002\u0010\u0014\u001a\u0006\b¡\u0001\u0010É\u0002R\u001d\u0010Î\u0002\u001a\u0004\u0018\u00010\u001b*\u00020f8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÌ\u0002\u0010Í\u0002R\u0017\u0010Ð\u0002\u001a\u0002078@X\u0080\u0004¢\u0006\b\u001a\u0006\bÏ\u0002\u0010¦\u0002R\u0018\u0010Ó\u0002\u001a\u00030Ñ\u00028WX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010Ò\u0002R\u001e\u0010Õ\u0002\u001a\u0002078VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÔ\u0002\u0010\u0014\u001a\u0006\bÿ\u0001\u0010¦\u0002R\u001e\u0010×\u0002\u001a\u0002078VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÖ\u0002\u0010\u0014\u001a\u0006\bì\u0001\u0010¦\u0002R\u0018\u0010Ú\u0002\u001a\u00030Ø\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¹\u0002\u0010Ù\u0002R\u0018\u0010Ý\u0002\u001a\u00030Û\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bñ\u0001\u0010Ü\u0002R\u0019\u0010à\u0002\u001a\u0004\u0018\u00010{8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÞ\u0002\u0010ß\u0002R\u001a\u0010â\u0002\u001a\u0005\u0018\u00010é\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010á\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006å\u0002"}, m150671d2 = {"Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/Composer;", "Landroidx/compose/runtime/Applier;", "applier", "Landroidx/compose/runtime/CompositionContext;", "parentContext", "Landroidx/compose/runtime/SlotTable;", "slotTable", "", "Landroidx/compose/runtime/RememberObserver;", "abandonSet", "Landroidx/compose/runtime/changelist/ChangeList;", "changes", "lateChanges", "Landroidx/compose/runtime/ControlledComposition;", "composition", "<init>", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/SlotTable;Ljava/util/Set;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/ControlledComposition;)V", "", "q1", "()V", "x0", "W", "", C14170v8.h.f104159W, "m1", "(I)V", "", "dataKey", "n1", "(ILjava/lang/Object;)V", "v0", "j1", "value", "w1", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/Anchor;", "d1", "()Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "o0", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "group", "p0", "(I)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "parentScope", "currentProviders", "v1", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/PersistentCompositionLocalMap;)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "providers", "b1", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "y0", "n0", "C0", "", "isNode", "data", "o1", "(ZLjava/lang/Object;)V", "objectKey", "Landroidx/compose/runtime/GroupKind;", "kind", "l1", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Landroidx/compose/runtime/Pending;", "newPending", "z0", "(ZLandroidx/compose/runtime/Pending;)V", "expectedNodeCount", "inserting", "A0", "(IZ)V", "u0", "(Z)V", "Y0", "index", "M0", "(I)I", "newCount", "u1", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "S0", "(IIII)I", "U0", "y1", "count", "t1", "k0", "oldGroup", "newGroup", "commonRoot", "c1", "(III)V", "nearestCommonRoot", "t0", "rGroupIndex", "recomposeKey", "m0", "Landroidx/compose/runtime/SlotReader;", "J0", "(Landroidx/compose/runtime/SlotReader;I)I", "k1", "h0", "Landroidx/compose/runtime/MovableContent;", "content", "locals", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "force", "N0", "(Landroidx/compose/runtime/MovableContent;Landroidx/compose/runtime/PersistentCompositionLocalMap;Ljava/lang/Object;Z)V", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "references", "K0", "(Ljava/util/List;)V", "R", "from", "to", "Landroidx/compose/runtime/RecomposeScopeImpl;", "invalidations", "Lkotlin/Function0;", "block", "W0", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/ControlledComposition;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/collection/ScopeMap;", "invalidationsRequested", "Landroidx/compose/runtime/Composable;", "s0", "(Landroidx/compose/runtime/collection/ScopeMap;Lkotlin/jvm/functions/Function2;)V", "R0", "(Landroidx/compose/runtime/SlotReader;I)Ljava/lang/Object;", "z1", "A1", "anchor", "a1", "(Landroidx/compose/runtime/Anchor;)V", "Z0", "groupBeingRemoved", "f1", "e1", "B0", "j0", "K", "V", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "O", "F", "P", "U", "i0", "H", "r0", "q0", "B", "i", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "factory", "(Lkotlin/jvm/functions/Function0;)V", "e", "g", "j", "J", "p1", "w0", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "P0", "()Ljava/lang/Object;", "Q0", TtmlNode.TAG_P, "(Ljava/lang/Object;)Z", "N", "", "w", "(C)Z", "s", "(Z)Z", "", "t", "(F)Z", "", "v", "(J)Z", "u", "(I)Z", "x1", "s1", "effect", "h", "Landroidx/compose/runtime/ProvidedValue;", "Q", "(Landroidx/compose/runtime/ProvidedValue;)V", "f", "", "values", "r", "([Landroidx/compose/runtime/ProvidedValue;)V", "S", "Landroidx/compose/runtime/CompositionLocal;", "C", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "o", "()Landroidx/compose/runtime/CompositionContext;", "scope", C13467f5.f100128o, "r1", "(Landroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)Z", "i1", CampaignEx.JSON_KEY_AD_K, "changed", "a", "y", "(I)Landroidx/compose/runtime/Composer;", "Landroidx/compose/runtime/ScopeUpdateScope;", "A", "()Landroidx/compose/runtime/ScopeUpdateScope;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/runtime/MovableContent;Ljava/lang/Object;)V", "L0", "l0", "T0", "V0", "(Landroidx/compose/runtime/collection/ScopeMap;)Z", "L", "E", "Landroidx/compose/runtime/RecomposeScope;", "m", "(Landroidx/compose/runtime/RecomposeScope;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/Applier;", "z", "()Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/CompositionContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/SlotTable;", "Ljava/util/Set;", "Landroidx/compose/runtime/changelist/ChangeList;", "Landroidx/compose/runtime/ControlledComposition;", "E0", "()Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/Stack;", "Landroidx/compose/runtime/Stack;", "pendingStack", "Landroidx/compose/runtime/Pending;", "pending", "I", "nodeIndex", "l", "groupNodeCount", "Landroidx/compose/runtime/IntStack;", "Landroidx/compose/runtime/IntStack;", "parentStateStack", "", "[I", "nodeCountOverrides", "Landroidx/collection/MutableIntIntMap;", "Landroidx/collection/MutableIntIntMap;", "nodeCountVirtualOverrides", "Z", "forceRecomposeScopes", "forciblyRecompose", "nodeExpected", "", "Landroidx/compose/runtime/Invalidation;", "Ljava/util/List;", "entersStack", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "parentProvider", "Landroidx/compose/runtime/collection/IntMap;", "Landroidx/compose/runtime/collection/IntMap;", "providerUpdates", "x", "providersInvalid", "providersInvalidStack", "reusing", "reusingGroup", "childrenComposing", "compositionToken", "D", "sourceMarkersEnabled", "androidx/compose/runtime/ComposerImpl$derivedStateObserver$1", "Landroidx/compose/runtime/ComposerImpl$derivedStateObserver$1;", "derivedStateObserver", "invalidateStack", "<set-?>", "O0", "()Z", "isComposing", "isDisposed$runtime_release", "isDisposed", "Landroidx/compose/runtime/SlotReader;", "I0", "()Landroidx/compose/runtime/SlotReader;", "h1", "(Landroidx/compose/runtime/SlotReader;)V", "reader", "getInsertTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "setInsertTable$runtime_release", "(Landroidx/compose/runtime/SlotTable;)V", "insertTable", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/SlotWriter;", "writer", "writerHasAProvider", "M", "providerCache", "G0", "()Landroidx/compose/runtime/changelist/ChangeList;", "setDeferredChanges$runtime_release", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "deferredChanges", "Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "changeListWriter", "Landroidx/compose/runtime/Anchor;", "insertAnchor", "Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/FixupList;", "insertFixups", "getInserting$annotations", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "H0", "(Landroidx/compose/runtime/SlotReader;)Ljava/lang/Object;", "node", "D0", "areChildrenComposing", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "getDefaultsInvalid$annotations", "defaultsInvalid", "getSkipping$annotations", "skipping", "Landroidx/compose/runtime/tooling/CompositionData;", "()Landroidx/compose/runtime/tooling/CompositionData;", "compositionData", "Landroidx/compose/runtime/CompositionLocalMap;", "()Landroidx/compose/runtime/CompositionLocalMap;", "currentCompositionLocalMap", "F0", "()Landroidx/compose/runtime/RecomposeScopeImpl;", "currentRecomposeScope", "()Landroidx/compose/runtime/RecomposeScope;", "recomposeScope", "CompositionContextHolder", "CompositionContextImpl", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposerImpl implements Composer {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int childrenComposing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int compositionToken;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean sourceMarkersEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ComposerImpl$derivedStateObserver$1 derivedStateObserver;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final Stack invalidateStack;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean isComposing;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private SlotReader reader;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private SlotTable insertTable;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private SlotWriter writer;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean writerHasAProvider;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private PersistentCompositionLocalMap providerCache;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private ChangeList deferredChanges;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final ComposerChangeListWriter changeListWriter;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private Anchor insertAnchor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private FixupList insertFixups;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private boolean inserting;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private int compoundKeyHash;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Applier applier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CompositionContext parentContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SlotTable slotTable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Set abandonSet;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ChangeList changes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ChangeList lateChanges;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ControlledComposition composition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Pending pending;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int nodeIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int groupNodeCount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int rGroupIndex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int[] nodeCountOverrides;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private MutableIntIntMap nodeCountVirtualOverrides;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean forceRecomposeScopes;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean forciblyRecompose;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean nodeExpected;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private IntMap providerUpdates;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean providersInvalid;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean reusing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Stack pendingStack = new Stack();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final IntStack parentStateStack = new IntStack();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final List invalidations = new ArrayList();

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final IntStack entersStack = new IntStack();

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private PersistentCompositionLocalMap parentProvider = PersistentCompositionLocalMapKt.m16540a();

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final IntStack providersInvalidStack = new IntStack();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int reusingGroup = -1;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextHolder;", "Landroidx/compose/runtime/ReusableRememberObserver;", "Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/ComposerImpl;", "ref", "<init>", "(Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "a", "()Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class CompositionContextHolder implements ReusableRememberObserver {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CompositionContextImpl ref;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.ref = compositionContextImpl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CompositionContextImpl getRef() {
            return this.ref;
        }

        @Override // androidx.compose.runtime.RememberObserver
        /* JADX INFO: renamed from: b */
        public void mo3050b() {
        }

        @Override // androidx.compose.runtime.RememberObserver
        /* JADX INFO: renamed from: c */
        public void mo3051c() {
            this.ref.m15054v();
        }

        @Override // androidx.compose.runtime.RememberObserver
        /* JADX INFO: renamed from: d */
        public void mo3052d() {
            this.ref.m15054v();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u001dH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u000b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0010¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0010¢\u0006\u0004\b(\u0010\rJ\u000f\u0010)\u001a\u00020\u000bH\u0010¢\u0006\u0004\b)\u0010\rJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0010¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0010¢\u0006\u0004\b.\u0010-J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010+\u001a\u00020*H\u0010¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u00102\u001a\u00020/H\u0010¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b5\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0005\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0006\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b<\u0010;R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R0\u0010E\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010'R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020F0#8\u0006¢\u0006\f\n\u0004\b<\u0010A\u001a\u0004\bG\u0010CR+\u0010M\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010J\u001a\u0004\bK\u0010\u001f\"\u0004\bL\u0010\"R\u0014\u0010N\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;R\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u001a\u0010U\u001a\u00020O8PX\u0090\u0004¢\u0006\f\u0012\u0004\bT\u0010\r\u001a\u0004\bS\u0010Q¨\u0006V"}, m150671d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/CompositionContext;", "", "compoundHashKey", "", "collectingParameterInformation", "collectingSourceInformation", "Landroidx/compose/runtime/CompositionObserverHolder;", "observerHolder", "<init>", "(Landroidx/compose/runtime/ComposerImpl;IZZLandroidx/compose/runtime/CompositionObserverHolder;)V", "", "v", "()V", "Landroidx/compose/runtime/Composer;", "composer", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/Composer;)V", "t", "Landroidx/compose/runtime/ControlledComposition;", "composition", "u", "(Landroidx/compose/runtime/ControlledComposition;)V", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "m", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "g", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "scope", "z", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "", "Landroidx/compose/runtime/tooling/CompositionData;", C13832nb.f102275Q, TtmlNode.TAG_P, "(Ljava/util/Set;)V", "s", "c", "Landroidx/compose/runtime/MovableContentStateReference;", "reference", "l", "(Landroidx/compose/runtime/MovableContentStateReference;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MovableContentState;", "o", "(Landroidx/compose/runtime/MovableContentStateReference;)Landroidx/compose/runtime/MovableContentState;", "data", C13832nb.f102296q, "(Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentState;)V", "r", "I", "h", "()I", "Z", "e", "()Z", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/CompositionObserverHolder;", "j", "()Landroidx/compose/runtime/CompositionObserverHolder;", "Ljava/util/Set;", "getInspectionTables", "()Ljava/util/Set;", "setInspectionTables", "inspectionTables", "Landroidx/compose/runtime/ComposerImpl;", "w", "composers", "<set-?>", "Landroidx/compose/runtime/MutableState;", "x", "y", "compositionLocalScope", "collectingCallByInformation", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", CampaignEx.JSON_KEY_AD_K, "getRecomposeCoroutineContext$runtime_release$annotations", "recomposeCoroutineContext", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class CompositionContextImpl extends CompositionContext {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int compoundHashKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean collectingParameterInformation;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean collectingSourceInformation;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final CompositionObserverHolder observerHolder;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Set inspectionTables;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Set composers = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final MutableState compositionLocalScope = SnapshotStateKt.m15826i(PersistentCompositionLocalMapKt.m16540a(), SnapshotStateKt.m15831n());

        public CompositionContextImpl(int i3, boolean z2, boolean z3, CompositionObserverHolder compositionObserverHolder) {
            this.compoundHashKey = i3;
            this.collectingParameterInformation = z2;
            this.collectingSourceInformation = z3;
            this.observerHolder = compositionObserverHolder;
        }

        /* JADX INFO: renamed from: x */
        private final PersistentCompositionLocalMap m15031x() {
            return (PersistentCompositionLocalMap) this.compositionLocalScope.getValue();
        }

        /* JADX INFO: renamed from: y */
        private final void m15032y(PersistentCompositionLocalMap persistentCompositionLocalMap) {
            this.compositionLocalScope.setValue(persistentCompositionLocalMap);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: a */
        public void mo15033a(ControlledComposition composition, Function2 content) {
            ComposerImpl.this.parentContext.mo15033a(composition, content);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: b */
        public void mo15034b(MovableContentStateReference reference) {
            ComposerImpl.this.parentContext.mo15034b(reference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: c */
        public void mo15035c() {
            ComposerImpl.this.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: d */
        public boolean mo15036d() {
            return ComposerImpl.this.parentContext.mo15036d();
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: e, reason: from getter */
        public boolean getCollectingParameterInformation() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getCollectingSourceInformation() {
            return this.collectingSourceInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: g */
        public PersistentCompositionLocalMap mo15039g() {
            return m15031x();
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: h, reason: from getter */
        public int getCompoundHashKey() {
            return this.compoundHashKey;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: i */
        public CoroutineContext getEffectCoroutineContext() {
            return ComposerImpl.this.parentContext.getEffectCoroutineContext();
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: j, reason: from getter */
        public CompositionObserverHolder getObserverHolder() {
            return this.observerHolder;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: k */
        public CoroutineContext mo15043k() {
            return CompositionKt.m15161f(ComposerImpl.this.getComposition());
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: l */
        public void mo15044l(MovableContentStateReference reference) {
            ComposerImpl.this.parentContext.mo15044l(reference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: m */
        public void mo15045m(ControlledComposition composition) {
            ComposerImpl.this.parentContext.mo15045m(ComposerImpl.this.getComposition());
            ComposerImpl.this.parentContext.mo15045m(composition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: n */
        public void mo15046n(MovableContentStateReference reference, MovableContentState data) {
            ComposerImpl.this.parentContext.mo15046n(reference, data);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: o */
        public MovableContentState mo15047o(MovableContentStateReference reference) {
            return ComposerImpl.this.parentContext.mo15047o(reference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: p */
        public void mo15048p(Set table) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(table);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: q */
        public void mo15049q(Composer composer) {
            Intrinsics.m151742h(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.mo15049q((ComposerImpl) composer);
            this.composers.add(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: r */
        public void mo15050r(ControlledComposition composition) {
            ComposerImpl.this.parentContext.mo15050r(composition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: s */
        public void mo15051s() {
            ComposerImpl.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: t */
        public void mo15052t(Composer composer) {
            Set<Set> set = this.inspectionTables;
            if (set != null) {
                for (Set set2 : set) {
                    Intrinsics.m151742h(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((ComposerImpl) composer).slotTable);
                }
            }
            TypeIntrinsics.m151797a(this.composers).remove(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: u */
        public void mo15053u(ControlledComposition composition) {
            ComposerImpl.this.parentContext.mo15053u(composition);
        }

        /* JADX INFO: renamed from: v */
        public final void m15054v() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set set = this.inspectionTables;
            if (set != null) {
                for (ComposerImpl composerImpl : this.composers) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(composerImpl.slotTable);
                    }
                }
            }
            this.composers.clear();
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final Set getComposers() {
            return this.composers;
        }

        /* JADX INFO: renamed from: z */
        public final void m15056z(PersistentCompositionLocalMap scope) {
            m15032y(scope);
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.runtime.ComposerImpl$derivedStateObserver$1] */
    public ComposerImpl(Applier applier, CompositionContext compositionContext, SlotTable slotTable, Set set, ChangeList changeList, ChangeList changeList2, ControlledComposition controlledComposition) {
        this.applier = applier;
        this.parentContext = compositionContext;
        this.slotTable = slotTable;
        this.abandonSet = set;
        this.changes = changeList;
        this.lateChanges = changeList2;
        this.composition = controlledComposition;
        this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation() || compositionContext.mo15036d();
        this.derivedStateObserver = new DerivedStateObserver() { // from class: androidx.compose.runtime.ComposerImpl$derivedStateObserver$1
            @Override // androidx.compose.runtime.DerivedStateObserver
            /* JADX INFO: renamed from: a */
            public void mo15057a(DerivedState derivedState) {
                this.f24658a.childrenComposing--;
            }

            @Override // androidx.compose.runtime.DerivedStateObserver
            /* JADX INFO: renamed from: b */
            public void mo15058b(DerivedState derivedState) {
                this.f24658a.childrenComposing++;
            }
        };
        this.invalidateStack = new Stack();
        SlotReader slotReaderM15606z = slotTable.m15606z();
        slotReaderM15606z.m15560d();
        this.reader = slotReaderM15606z;
        SlotTable slotTable2 = new SlotTable();
        if (compositionContext.getCollectingSourceInformation()) {
            slotTable2.m15594h();
        }
        if (compositionContext.mo15036d()) {
            slotTable2.m15593g();
        }
        this.insertTable = slotTable2;
        SlotWriter slotWriterM15584A = slotTable2.m15584A();
        slotWriterM15584A.m15740L(true);
        this.writer = slotWriterM15584A;
        this.changeListWriter = new ComposerChangeListWriter(this, this.changes);
        SlotReader slotReaderM15606z2 = this.insertTable.m15606z();
        try {
            Anchor anchorM15558a = slotReaderM15606z2.m15558a(0);
            slotReaderM15606z2.m15560d();
            this.insertAnchor = anchorM15558a;
            this.insertFixups = new FixupList();
        } catch (Throwable th) {
            slotReaderM15606z2.m15560d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: A0 */
    private final void m14947A0(int expectedNodeCount, boolean inserting) {
        Pending pending = (Pending) this.pendingStack.m15867g();
        if (pending != null && !inserting) {
            pending.m15362l(pending.getGroupIndex() + 1);
        }
        this.pending = pending;
        this.nodeIndex = this.parentStateStack.m15264i() + expectedNodeCount;
        this.rGroupIndex = this.parentStateStack.m15264i();
        this.groupNodeCount = this.parentStateStack.m15264i() + expectedNodeCount;
    }

    /* JADX INFO: renamed from: A1 */
    private final void m14948A1() {
        if (this.nodeExpected) {
            ComposerKt.m15097s("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX INFO: renamed from: B0 */
    private final void m14949B0() {
        this.changeListWriter.m15965n();
        if (!this.pendingStack.m15863c()) {
            ComposerKt.m15097s("Start/end imbalance");
        }
        m14982j0();
    }

    /* JADX INFO: renamed from: C0 */
    private final void m14950C0() {
        SlotTable slotTable = new SlotTable();
        if (this.sourceMarkersEnabled) {
            slotTable.m15594h();
        }
        if (this.parentContext.mo15036d()) {
            slotTable.m15593g();
        }
        this.insertTable = slotTable;
        SlotWriter slotWriterM15584A = slotTable.m15584A();
        slotWriterM15584A.m15740L(true);
        this.writer = slotWriterM15584A;
    }

    /* JADX INFO: renamed from: H0 */
    private final Object m14951H0(SlotReader slotReader) {
        return slotReader.m15549L(slotReader.getParent());
    }

    /* JADX INFO: renamed from: J0 */
    private final int m14952J0(SlotReader slotReader, int i3) {
        Object objM15582z;
        if (!slotReader.m15544G(i3)) {
            int iM15540C = slotReader.m15540C(i3);
            if (iM15540C == 207 && (objM15582z = slotReader.m15582z(i3)) != null && !Intrinsics.m151739e(objM15582z, Composer.INSTANCE.m14946a())) {
                iM15540C = objM15582z.hashCode();
            }
            return iM15540C;
        }
        Object objM15541D = slotReader.m15541D(i3);
        if (objM15541D == null) {
            return 0;
        }
        if (objM15541D instanceof Enum) {
            return ((Enum) objM15541D).ordinal();
        }
        if (objM15541D instanceof MovableContent) {
            return 126665345;
        }
        return objM15541D.hashCode();
    }

    /* JADX INFO: renamed from: K0 */
    private final void m14953K0(List references) throws Throwable {
        ComposerChangeListWriter composerChangeListWriter;
        ChangeList changeList;
        SlotTable slotTable;
        Anchor anchor;
        SlotReader slotReader;
        int[] iArr;
        IntMap intMap;
        ChangeList changeList2;
        ComposerChangeListWriter composerChangeListWriter2;
        SlotTable slotTable2;
        SlotReader slotReader2;
        int i3 = 1;
        ComposerChangeListWriter composerChangeListWriter3 = this.changeListWriter;
        ChangeList changeList3 = this.lateChanges;
        ChangeList changeList4 = composerChangeListWriter3.getChangeList();
        try {
            composerChangeListWriter3.m15944T(changeList3);
            this.changeListWriter.m15942R();
            int size = references.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                try {
                    Pair pair = (Pair) references.get(i5);
                    final MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.getFirst();
                    MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) pair.getSecond();
                    Anchor anchor2 = movableContentStateReference.getAnchor();
                    int iM15590b = movableContentStateReference.getSlotTable().m15590b(anchor2);
                    IntRef intRef = new IntRef(i4, i3, null);
                    this.changeListWriter.m15958e(intRef, anchor2);
                    if (movableContentStateReference2 == null) {
                        if (Intrinsics.m151739e(movableContentStateReference.getSlotTable(), this.insertTable)) {
                            m14989n0();
                        }
                        final SlotReader slotReaderM15606z = movableContentStateReference.getSlotTable().m15606z();
                        try {
                            slotReaderM15606z.m15552Q(iM15590b);
                            this.changeListWriter.m15976z(iM15590b);
                            final ChangeList changeList5 = new ChangeList();
                            slotReader2 = slotReaderM15606z;
                            try {
                                m14962X0(this, null, null, null, null, new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168231invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168231invoke() {
                                        ComposerChangeListWriter composerChangeListWriter4 = this.f24659g.changeListWriter;
                                        ChangeList changeList6 = changeList5;
                                        ComposerImpl composerImpl = this.f24659g;
                                        SlotReader slotReader3 = slotReaderM15606z;
                                        MovableContentStateReference movableContentStateReference3 = movableContentStateReference;
                                        ChangeList changeList7 = composerChangeListWriter4.getChangeList();
                                        try {
                                            composerChangeListWriter4.m15944T(changeList6);
                                            SlotReader reader = composerImpl.getReader();
                                            int[] iArr2 = composerImpl.nodeCountOverrides;
                                            IntMap intMap2 = composerImpl.providerUpdates;
                                            composerImpl.nodeCountOverrides = null;
                                            composerImpl.providerUpdates = null;
                                            try {
                                                composerImpl.m15019h1(slotReader3);
                                                ComposerChangeListWriter composerChangeListWriter5 = composerImpl.changeListWriter;
                                                boolean implicitRootStart = composerChangeListWriter5.getImplicitRootStart();
                                                try {
                                                    composerChangeListWriter5.m15945U(false);
                                                    composerImpl.m14955N0(movableContentStateReference3.getContent(), movableContentStateReference3.getLocals(), movableContentStateReference3.getParameter(), true);
                                                    composerChangeListWriter5.m15945U(implicitRootStart);
                                                    Unit unit = Unit.f175455a;
                                                    composerImpl.m15019h1(reader);
                                                    composerImpl.nodeCountOverrides = iArr2;
                                                    composerImpl.providerUpdates = intMap2;
                                                    composerChangeListWriter4.m15944T(changeList7);
                                                } catch (Throwable th) {
                                                    composerChangeListWriter5.m15945U(implicitRootStart);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                composerImpl.m15019h1(reader);
                                                composerImpl.nodeCountOverrides = iArr2;
                                                composerImpl.providerUpdates = intMap2;
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            composerChangeListWriter4.m15944T(changeList7);
                                            throw th3;
                                        }
                                    }
                                }, 15, null);
                                this.changeListWriter.m15969s(changeList5, intRef);
                                Unit unit = Unit.f175455a;
                                slotReader2.m15560d();
                            } catch (Throwable th) {
                                th = th;
                                slotReader2.m15560d();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            slotReader2 = slotReaderM15606z;
                        }
                    } else {
                        MovableContentState movableContentStateMo15047o = this.parentContext.mo15047o(movableContentStateReference2);
                        if (movableContentStateMo15047o == null || (slotTable = movableContentStateMo15047o.getSlotTable()) == null) {
                            slotTable = movableContentStateReference2.getSlotTable();
                        }
                        if (movableContentStateMo15047o == null || (slotTable2 = movableContentStateMo15047o.getSlotTable()) == null || (anchor = slotTable2.m15589a(0)) == null) {
                            anchor = movableContentStateReference2.getAnchor();
                        }
                        List listM15095q = ComposerKt.m15095q(slotTable, anchor);
                        if (!listM15095q.isEmpty()) {
                            this.changeListWriter.m15953b(listM15095q, intRef);
                            if (Intrinsics.m151739e(movableContentStateReference.getSlotTable(), this.slotTable)) {
                                int iM15590b2 = this.slotTable.m15590b(anchor2);
                                m14997t1(iM15590b2, m15005y1(iM15590b2) + listM15095q.size());
                            }
                        }
                        this.changeListWriter.m15955c(movableContentStateMo15047o, this.parentContext, movableContentStateReference2, movableContentStateReference);
                        SlotReader slotReaderM15606z2 = slotTable.m15606z();
                        try {
                            SlotReader reader = getReader();
                            int[] iArr2 = this.nodeCountOverrides;
                            IntMap intMap2 = this.providerUpdates;
                            this.nodeCountOverrides = null;
                            this.providerUpdates = null;
                            try {
                                m15019h1(slotReaderM15606z2);
                                int iM15590b3 = slotTable.m15590b(anchor);
                                slotReaderM15606z2.m15552Q(iM15590b3);
                                this.changeListWriter.m15976z(iM15590b3);
                                ChangeList changeList6 = new ChangeList();
                                ComposerChangeListWriter composerChangeListWriter4 = this.changeListWriter;
                                ChangeList changeList7 = composerChangeListWriter4.getChangeList();
                                try {
                                    composerChangeListWriter4.m15944T(changeList6);
                                    ComposerChangeListWriter composerChangeListWriter5 = this.changeListWriter;
                                    boolean implicitRootStart = composerChangeListWriter5.getImplicitRootStart();
                                    try {
                                        composerChangeListWriter5.m15945U(false);
                                        ControlledComposition composition = movableContentStateReference2.getComposition();
                                        ControlledComposition composition2 = movableContentStateReference.getComposition();
                                        Integer numValueOf = Integer.valueOf(slotReaderM15606z2.getCurrent());
                                        intMap = intMap2;
                                        changeList2 = changeList7;
                                        iArr = iArr2;
                                        slotReader = slotReaderM15606z2;
                                        composerChangeListWriter2 = composerChangeListWriter4;
                                        try {
                                            m14960W0(composition, composition2, numValueOf, movableContentStateReference2.getInvalidations(), new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m168232invoke();
                                                    return Unit.f175455a;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m168232invoke() {
                                                    this.f24663g.m14955N0(movableContentStateReference.getContent(), movableContentStateReference.getLocals(), movableContentStateReference.getParameter(), true);
                                                }
                                            });
                                            try {
                                                composerChangeListWriter5.m15945U(implicitRootStart);
                                                try {
                                                    composerChangeListWriter2.m15944T(changeList2);
                                                    this.changeListWriter.m15969s(changeList6, intRef);
                                                    Unit unit2 = Unit.f175455a;
                                                    try {
                                                        m15019h1(reader);
                                                        this.nodeCountOverrides = iArr;
                                                        this.providerUpdates = intMap;
                                                        slotReader.m15560d();
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        slotReader.m15560d();
                                                        throw th;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    m15019h1(reader);
                                                    this.nodeCountOverrides = iArr;
                                                    this.providerUpdates = intMap;
                                                    throw th;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                composerChangeListWriter2.m15944T(changeList2);
                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            composerChangeListWriter5.m15945U(implicitRootStart);
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        iArr = iArr2;
                                        slotReader = slotReaderM15606z2;
                                        intMap = intMap2;
                                        composerChangeListWriter2 = composerChangeListWriter4;
                                        changeList2 = changeList7;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    iArr = iArr2;
                                    slotReader = slotReaderM15606z2;
                                    intMap = intMap2;
                                    changeList2 = changeList7;
                                    composerChangeListWriter2 = composerChangeListWriter4;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                iArr = iArr2;
                                slotReader = slotReaderM15606z2;
                                intMap = intMap2;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            slotReader = slotReaderM15606z2;
                        }
                    }
                    try {
                        this.changeListWriter.m15947W();
                        i3 = 1;
                        i5++;
                        size = size;
                        changeList4 = changeList4;
                        composerChangeListWriter3 = composerChangeListWriter3;
                        i4 = 0;
                    } catch (Throwable th11) {
                        th = th11;
                        changeList = changeList4;
                        composerChangeListWriter = composerChangeListWriter3;
                        composerChangeListWriter.m15944T(changeList);
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    composerChangeListWriter3 = composerChangeListWriter3;
                    changeList4 = changeList4;
                }
            }
            ComposerChangeListWriter composerChangeListWriter6 = composerChangeListWriter3;
            ChangeList changeList8 = changeList4;
            this.changeListWriter.m15961h();
            this.changeListWriter.m15976z(0);
            composerChangeListWriter6.m15944T(changeList8);
        } catch (Throwable th13) {
            th = th13;
            composerChangeListWriter = composerChangeListWriter3;
            changeList = changeList4;
        }
    }

    /* JADX INFO: renamed from: M0 */
    private final int m14954M0(int index) {
        return (-2) - index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public final void m14955N0(final MovableContent content, PersistentCompositionLocalMap locals, final Object parameter, boolean force) {
        mo14913P(126665345, content);
        m15002w1(parameter);
        int compoundKeyHash = getCompoundKeyHash();
        try {
            this.compoundKeyHash = 126665345;
            boolean z2 = false;
            if (getInserting()) {
                SlotWriter.m15721v0(this.writer, 0, 1, null);
            }
            if (!getInserting() && !Intrinsics.m151739e(this.reader.m15568l(), locals)) {
                z2 = true;
            }
            if (z2) {
                m14970b1(locals);
            }
            m14986l1(InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, ComposerKt.m15060A(), GroupKind.INSTANCE.m15244a(), locals);
            this.providerCache = null;
            if (!getInserting() || force) {
                boolean z3 = this.providersInvalid;
                this.providersInvalid = z2;
                ActualJvm_jvmKt.m14854d(this, ComposableLambdaKt.m16514c(316014703, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15059b(Composer composer, int i3) {
                        if ((i3 & 3) == 2 && composer.mo14921b()) {
                            composer.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(316014703, i3, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3293)");
                        }
                        content.getContent().invoke(parameter, composer, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m15059b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }));
                this.providersInvalid = z3;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.mo15044l(new MovableContentStateReference(content, parameter, getComposition(), this.insertTable, slotWriter.m15733E(slotWriter.m15738H0(slotWriter.getParent())), CollectionsKt.m151042n(), m14991o0()));
            }
        } finally {
            m15000v0();
            this.providerCache = null;
            this.compoundKeyHash = compoundKeyHash;
            mo14918U();
        }
    }

    /* JADX INFO: renamed from: R0 */
    private final Object m14956R0(SlotReader slotReader, int i3) {
        return slotReader.m15549L(i3);
    }

    /* JADX INFO: renamed from: S0 */
    private final int m14957S0(int groupLocation, int group, int recomposeGroup, int recomposeIndex) {
        int iM15551P = this.reader.m15551P(group);
        while (iM15551P != recomposeGroup && !this.reader.m15547J(iM15551P)) {
            iM15551P = this.reader.m15551P(iM15551P);
        }
        if (this.reader.m15547J(iM15551P)) {
            recomposeIndex = 0;
        }
        if (iM15551P == group) {
            return recomposeIndex;
        }
        int iM15005y1 = (m15005y1(iM15551P) - this.reader.m15550N(group)) + recomposeIndex;
        loop1: while (recomposeIndex < iM15005y1 && iM15551P != groupLocation) {
            iM15551P++;
            while (iM15551P < groupLocation) {
                int iM15542E = this.reader.m15542E(iM15551P) + iM15551P;
                if (groupLocation >= iM15542E) {
                    recomposeIndex += this.reader.m15547J(iM15551P) ? 1 : m15005y1(iM15551P);
                    iM15551P = iM15542E;
                }
            }
            break loop1;
        }
        return recomposeIndex;
    }

    /* JADX INFO: renamed from: U0 */
    private final int m14958U0(int group) {
        int iM15551P = this.reader.m15551P(group) + 1;
        int i3 = 0;
        while (iM15551P < group) {
            if (!this.reader.m15544G(iM15551P)) {
                i3++;
            }
            iM15551P += this.reader.m15542E(iM15551P);
        }
        return i3;
    }

    /* JADX INFO: renamed from: W */
    private final void m14959W() {
        m14982j0();
        this.pendingStack.m15861a();
        this.parentStateStack.m15256a();
        this.entersStack.m15256a();
        this.providersInvalidStack.m15256a();
        this.providerUpdates = null;
        this.insertFixups.m15977b();
        this.compoundKeyHash = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.forciblyRecompose = false;
        this.reusingGroup = -1;
        if (!this.reader.getClosed()) {
            this.reader.m15560d();
        }
        if (this.writer.getClosed()) {
            return;
        }
        m14950C0();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    /* JADX INFO: renamed from: W0 */
    private final Object m14960W0(ControlledComposition from, ControlledComposition to, Integer index, List invalidations, Function0 block) {
        Object objInvoke;
        boolean z2 = this.isComposing;
        int i3 = this.nodeIndex;
        try {
            this.isComposing = true;
            this.nodeIndex = 0;
            int size = invalidations.size();
            for (int i4 = 0; i4 < size; i4++) {
                Pair pair = (Pair) invalidations.get(i4);
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) pair.getFirst();
                Object second = pair.getSecond();
                if (second != null) {
                    m15026r1(recomposeScopeImpl, second);
                } else {
                    m15026r1(recomposeScopeImpl, null);
                }
            }
            if (from == null) {
                objInvoke = block.invoke();
            } else {
                objInvoke = from.mo15138o(to, index != null ? index.intValue() : -1, block);
                if (objInvoke == null) {
                    objInvoke = block.invoke();
                }
            }
            return objInvoke;
        } finally {
            this.isComposing = z2;
            this.nodeIndex = i3;
        }
    }

    /* JADX INFO: renamed from: X0 */
    static /* synthetic */ Object m14962X0(ComposerImpl composerImpl, ControlledComposition controlledComposition, ControlledComposition controlledComposition2, Integer num, List list, Function0 function0, int i3, Object obj) {
        ControlledComposition controlledComposition3 = (i3 & 1) != 0 ? null : controlledComposition;
        ControlledComposition controlledComposition4 = (i3 & 2) != 0 ? null : controlledComposition2;
        Integer num2 = (i3 & 4) != 0 ? null : num;
        if ((i3 & 8) != 0) {
            list = CollectionsKt.m151042n();
        }
        return composerImpl.m14960W0(controlledComposition3, controlledComposition4, num2, list, function0);
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m14964Y0() {
        boolean z2 = this.isComposing;
        this.isComposing = true;
        int parent = this.reader.getParent();
        int iM15542E = this.reader.m15542E(parent) + parent;
        int i3 = this.nodeIndex;
        int compoundKeyHash = getCompoundKeyHash();
        int i4 = this.groupNodeCount;
        int i5 = this.rGroupIndex;
        Invalidation invalidationM15104z = ComposerKt.m15104z(this.invalidations, this.reader.getCurrent(), iM15542E);
        boolean z3 = false;
        int i6 = parent;
        while (invalidationM15104z != null) {
            int location = invalidationM15104z.getLocation();
            ComposerKt.m15074O(this.invalidations, location);
            if (invalidationM15104z.m15269d()) {
                this.reader.m15552Q(location);
                int current = this.reader.getCurrent();
                m14972c1(i6, current, parent);
                this.nodeIndex = m14957S0(location, current, parent, i3);
                this.rGroupIndex = m14958U0(current);
                int iM15551P = this.reader.m15551P(current);
                this.compoundKeyHash = m14987m0(iM15551P, m14958U0(iM15551P), parent, compoundKeyHash);
                this.providerCache = null;
                invalidationM15104z.getScope().m15411g(this);
                this.providerCache = null;
                this.reader.m15553R(parent);
                i6 = current;
                z3 = true;
            } else {
                this.invalidateStack.m15868h(invalidationM15104z.getScope());
                invalidationM15104z.getScope().m15428y();
                this.invalidateStack.m15867g();
            }
            invalidationM15104z = ComposerKt.m15104z(this.invalidations, this.reader.getCurrent(), iM15542E);
        }
        if (z3) {
            m14972c1(i6, parent, parent);
            this.reader.m15555T();
            int iM15005y1 = m15005y1(parent);
            this.nodeIndex = i3 + iM15005y1;
            this.groupNodeCount = i4 + iM15005y1;
            this.rGroupIndex = i5;
        } else {
            m14985k1();
        }
        this.compoundKeyHash = compoundKeyHash;
        this.isComposing = z2;
    }

    /* JADX INFO: renamed from: Z0 */
    private final void m14966Z0() {
        m14978f1(this.reader.getCurrent());
        this.changeListWriter.m15940P();
    }

    /* JADX INFO: renamed from: a1 */
    private final void m14968a1(Anchor anchor) {
        if (this.insertFixups.m15982g()) {
            this.changeListWriter.m15970t(anchor, this.insertTable);
        } else {
            this.changeListWriter.m15971u(anchor, this.insertTable, this.insertFixups);
            this.insertFixups = new FixupList();
        }
    }

    /* JADX INFO: renamed from: b1 */
    private final void m14970b1(PersistentCompositionLocalMap providers) {
        IntMap intMap = this.providerUpdates;
        if (intMap == null) {
            intMap = new IntMap(0, 1, null);
            this.providerUpdates = intMap;
        }
        intMap.m16056b(this.reader.getCurrent(), providers);
    }

    /* JADX INFO: renamed from: c1 */
    private final void m14972c1(int oldGroup, int newGroup, int commonRoot) {
        SlotReader slotReader = this.reader;
        int iM15071L = ComposerKt.m15071L(slotReader, oldGroup, newGroup, commonRoot);
        while (oldGroup > 0 && oldGroup != iM15071L) {
            if (slotReader.m15547J(oldGroup)) {
                this.changeListWriter.m15935A();
            }
            oldGroup = slotReader.m15551P(oldGroup);
        }
        m14996t0(newGroup, iM15071L);
    }

    /* JADX INFO: renamed from: d1 */
    private final Anchor m14974d1() {
        int i3;
        int i4;
        if (getInserting()) {
            if (!ComposerKt.m15068I(this.writer)) {
                return null;
            }
            int currentGroup = this.writer.getCurrentGroup() - 1;
            int iM15738H0 = this.writer.m15738H0(currentGroup);
            while (true) {
                int i5 = iM15738H0;
                i4 = currentGroup;
                currentGroup = i5;
                if (currentGroup == this.writer.getParent() || currentGroup < 0) {
                    break;
                }
                iM15738H0 = this.writer.m15738H0(currentGroup);
            }
            return this.writer.m15733E(i4);
        }
        if (!ComposerKt.m15067H(this.reader)) {
            return null;
        }
        int current = this.reader.getCurrent() - 1;
        int iM15551P = this.reader.m15551P(current);
        while (true) {
            int i6 = iM15551P;
            i3 = current;
            current = i6;
            if (current == this.reader.getParent() || current < 0) {
                break;
            }
            iM15551P = this.reader.m15551P(current);
        }
        return this.reader.m15558a(i3);
    }

    /* JADX INFO: renamed from: e1 */
    private final void m14976e1() {
        if (this.slotTable.m15595j()) {
            ChangeList changeList = new ChangeList();
            this.deferredChanges = changeList;
            SlotReader slotReaderM15606z = this.slotTable.m15606z();
            try {
                this.reader = slotReaderM15606z;
                ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
                ChangeList changeList2 = composerChangeListWriter.getChangeList();
                try {
                    composerChangeListWriter.m15944T(changeList);
                    m14978f1(0);
                    this.changeListWriter.m15937M();
                    composerChangeListWriter.m15944T(changeList2);
                    Unit unit = Unit.f175455a;
                    slotReaderM15606z.m15560d();
                } catch (Throwable th) {
                    composerChangeListWriter.m15944T(changeList2);
                    throw th;
                }
            } catch (Throwable th2) {
                slotReaderM15606z.m15560d();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    private final void m14978f1(int groupBeingRemoved) {
        m14980g1(this, groupBeingRemoved, false, 0);
        this.changeListWriter.m15962i();
    }

    /* JADX INFO: renamed from: g1 */
    private static final int m14980g1(ComposerImpl composerImpl, int i3, boolean z2, int i4) {
        SlotReader slotReader = composerImpl.reader;
        if (!slotReader.m15543F(i3)) {
            if (!slotReader.m15561e(i3)) {
                if (slotReader.m15547J(i3)) {
                    return 1;
                }
                return slotReader.m15550N(i3);
            }
            int iM15542E = slotReader.m15542E(i3) + i3;
            int iM14980g1 = 0;
            for (int iM15542E2 = i3 + 1; iM15542E2 < iM15542E; iM15542E2 += slotReader.m15542E(iM15542E2)) {
                boolean zM15547J = slotReader.m15547J(iM15542E2);
                if (zM15547J) {
                    composerImpl.changeListWriter.m15962i();
                    composerImpl.changeListWriter.m15973w(slotReader.m15549L(iM15542E2));
                }
                iM14980g1 += m14980g1(composerImpl, iM15542E2, zM15547J || z2, zM15547J ? 0 : i4 + iM14980g1);
                if (zM15547J) {
                    composerImpl.changeListWriter.m15962i();
                    composerImpl.changeListWriter.m15935A();
                }
            }
            if (slotReader.m15547J(i3)) {
                return 1;
            }
            return iM14980g1;
        }
        int iM15540C = slotReader.m15540C(i3);
        Object objM15541D = slotReader.m15541D(i3);
        if (iM15540C != 126665345 || !(objM15541D instanceof MovableContent)) {
            if (iM15540C != 206 || !Intrinsics.m151739e(objM15541D, ComposerKt.m15065F())) {
                if (slotReader.m15547J(i3)) {
                    return 1;
                }
                return slotReader.m15550N(i3);
            }
            Object objM15539B = slotReader.m15539B(i3, 0);
            CompositionContextHolder compositionContextHolder = objM15539B instanceof CompositionContextHolder ? (CompositionContextHolder) objM15539B : null;
            if (compositionContextHolder != null) {
                for (ComposerImpl composerImpl2 : compositionContextHolder.getRef().getComposers()) {
                    composerImpl2.m14976e1();
                    composerImpl.parentContext.mo15050r(composerImpl2.getComposition());
                }
            }
            return slotReader.m15550N(i3);
        }
        MovableContent movableContent = (MovableContent) objM15541D;
        Object objM15539B2 = slotReader.m15539B(i3, 0);
        Anchor anchorM15558a = slotReader.m15558a(i3);
        List listM15101w = ComposerKt.m15101w(composerImpl.invalidations, i3, slotReader.m15542E(i3) + i3);
        ArrayList arrayList = new ArrayList(listM15101w.size());
        int size = listM15101w.size();
        for (int i5 = 0; i5 < size; i5++) {
            Invalidation invalidation = (Invalidation) listM15101w.get(i5);
            arrayList.add(TuplesKt.m150704a(invalidation.getScope(), invalidation.getCom.ironsource.mediationsdk.d.j java.lang.String()));
        }
        MovableContentStateReference movableContentStateReference = new MovableContentStateReference(movableContent, objM15539B2, composerImpl.getComposition(), composerImpl.slotTable, anchorM15558a, arrayList, composerImpl.m14993p0(i3));
        composerImpl.parentContext.mo15034b(movableContentStateReference);
        composerImpl.changeListWriter.m15936L();
        composerImpl.changeListWriter.m15938N(composerImpl.getComposition(), composerImpl.parentContext, movableContentStateReference);
        if (!z2) {
            return slotReader.m15550N(i3);
        }
        composerImpl.changeListWriter.m15963j(i4, i3);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    /* JADX INFO: renamed from: h0 */
    private final void m14981h0() {
        RecomposeScopeImpl recomposeScopeImpl;
        boolean z2;
        if (getInserting()) {
            ControlledComposition composition = getComposition();
            Intrinsics.m151742h(composition, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            RecomposeScopeImpl recomposeScopeImpl2 = new RecomposeScopeImpl((CompositionImpl) composition);
            this.invalidateStack.m15868h(recomposeScopeImpl2);
            m15029x1(recomposeScopeImpl2);
            recomposeScopeImpl2.m15408I(this.compositionToken);
            return;
        }
        Invalidation invalidationM15074O = ComposerKt.m15074O(this.invalidations, this.reader.getParent());
        Object objM15548K = this.reader.m15548K();
        if (Intrinsics.m151739e(objM15548K, Composer.INSTANCE.m14946a())) {
            ControlledComposition composition2 = getComposition();
            Intrinsics.m151742h(composition2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            recomposeScopeImpl = new RecomposeScopeImpl((CompositionImpl) composition2);
            m15029x1(recomposeScopeImpl);
        } else {
            Intrinsics.m151742h(objM15548K, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            recomposeScopeImpl = (RecomposeScopeImpl) objM15548K;
        }
        if (invalidationM15074O == null) {
            boolean zM15417m = recomposeScopeImpl.m15417m();
            if (zM15417m) {
                recomposeScopeImpl.m15405D(false);
            }
            z2 = zM15417m;
        }
        recomposeScopeImpl.m15406E(z2);
        this.invalidateStack.m15868h(recomposeScopeImpl);
        recomposeScopeImpl.m15408I(this.compositionToken);
    }

    /* JADX INFO: renamed from: j0 */
    private final void m14982j0() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compoundKeyHash = 0;
        this.nodeExpected = false;
        this.changeListWriter.m15943S();
        this.invalidateStack.m15861a();
        m14984k0();
    }

    /* JADX INFO: renamed from: j1 */
    private final void m14983j1() {
        this.groupNodeCount += this.reader.m15554S();
    }

    /* JADX INFO: renamed from: k0 */
    private final void m14984k0() {
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    /* JADX INFO: renamed from: k1 */
    private final void m14985k1() {
        this.groupNodeCount = this.reader.m15578v();
        this.reader.m15555T();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x017a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d7  */
    /* JADX INFO: renamed from: l1 */
    private final void m14986l1(int key, Object objectKey, int kind, Object data) {
        int iRotateLeft;
        GroupKind.Companion companion;
        boolean z2;
        Pending pending;
        boolean z3;
        Pending pending2;
        int currentGroup;
        Pending pending3;
        Object objM14946a = objectKey;
        m14948A1();
        int i3 = this.rGroupIndex;
        if (objM14946a == null) {
            if (data == null || key != 207 || Intrinsics.m151739e(data, Composer.INSTANCE.m14946a())) {
                iRotateLeft = i3 ^ Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ key, 3);
            } else {
                this.compoundKeyHash = i3 ^ Integer.rotateLeft(data.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
            }
            if (objM14946a == null) {
                this.rGroupIndex++;
            }
            companion = GroupKind.INSTANCE;
            if (kind != companion.m15244a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            pending = null;
            if (getInserting()) {
                this.reader.m15559c();
                currentGroup = this.writer.getCurrentGroup();
                if (z2) {
                    this.writer.m15775m1(key, Composer.INSTANCE.m14946a());
                } else if (data != null) {
                    SlotWriter slotWriter = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter.m15769i1(key, objM14946a, data);
                } else {
                    SlotWriter slotWriter2 = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter2.m15772k1(key, objM14946a);
                }
                pending3 = this.pending;
                if (pending3 != null) {
                    KeyInfo keyInfo = new KeyInfo(key, -1, m14954M0(currentGroup), -1, 0);
                    pending3.m15359i(keyInfo, this.nodeIndex - pending3.getStartIndex());
                    pending3.m15358h(keyInfo);
                }
                m15006z0(z2, null);
                return;
            }
            if (kind != companion.m15245b() && this.reusing) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.pending == null) {
                int iM15570n = this.reader.m15570n();
                if (z3 && iM15570n == key && Intrinsics.m151739e(objectKey, this.reader.m15571o())) {
                    m14992o1(z2, data);
                } else {
                    this.pending = new Pending(this.reader.m15564h(), this.nodeIndex);
                }
            }
            pending2 = this.pending;
            if (pending2 != null) {
                KeyInfo keyInfoM15354d = pending2.m15354d(key, objectKey);
                if (!z3 || keyInfoM15354d == null) {
                    this.reader.m15559c();
                    this.inserting = true;
                    this.providerCache = null;
                    m15004y0();
                    this.writer.m15739I();
                    int currentGroup2 = this.writer.getCurrentGroup();
                    if (z2) {
                        this.writer.m15775m1(key, Composer.INSTANCE.m14946a());
                    } else if (data != null) {
                        SlotWriter slotWriter3 = this.writer;
                        if (objM14946a == null) {
                            objM14946a = Composer.INSTANCE.m14946a();
                        }
                        slotWriter3.m15769i1(key, objM14946a, data);
                    } else {
                        SlotWriter slotWriter4 = this.writer;
                        if (objM14946a == null) {
                            objM14946a = Composer.INSTANCE.m14946a();
                        }
                        slotWriter4.m15772k1(key, objM14946a);
                    }
                    this.insertAnchor = this.writer.m15733E(currentGroup2);
                    KeyInfo keyInfo2 = new KeyInfo(key, -1, m14954M0(currentGroup2), -1, 0);
                    pending2.m15359i(keyInfo2, this.nodeIndex - pending2.getStartIndex());
                    pending2.m15358h(keyInfo2);
                    pending = new Pending(new ArrayList(), z2 ? 0 : this.nodeIndex);
                } else {
                    pending2.m15358h(keyInfoM15354d);
                    int location = keyInfoM15354d.getLocation();
                    this.nodeIndex = pending2.m15357g(keyInfoM15354d) + pending2.getStartIndex();
                    int iM15363m = pending2.m15363m(keyInfoM15354d);
                    int groupIndex = iM15363m - pending2.getGroupIndex();
                    pending2.m15361k(iM15363m, pending2.getGroupIndex());
                    this.changeListWriter.m15975y(location);
                    this.reader.m15552Q(location);
                    if (groupIndex > 0) {
                        this.changeListWriter.m15972v(groupIndex);
                    }
                    m14992o1(z2, data);
                }
            }
            m15006z0(z2, pending);
        }
        iRotateLeft = Integer.rotateLeft((objM14946a instanceof Enum ? ((Enum) objM14946a).ordinal() : objectKey.hashCode()) ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
        this.compoundKeyHash = iRotateLeft;
        if (objM14946a == null) {
            this.rGroupIndex++;
        }
        companion = GroupKind.INSTANCE;
        if (kind != companion.m15244a()) {
            z2 = true;
        } else {
            z2 = false;
        }
        pending = null;
        if (getInserting()) {
            this.reader.m15559c();
            currentGroup = this.writer.getCurrentGroup();
            if (z2) {
                this.writer.m15775m1(key, Composer.INSTANCE.m14946a());
            } else if (data != null) {
                SlotWriter slotWriter5 = this.writer;
                if (objM14946a == null) {
                    objM14946a = Composer.INSTANCE.m14946a();
                }
                slotWriter5.m15769i1(key, objM14946a, data);
            } else {
                SlotWriter slotWriter6 = this.writer;
                if (objM14946a == null) {
                    objM14946a = Composer.INSTANCE.m14946a();
                }
                slotWriter6.m15772k1(key, objM14946a);
            }
            pending3 = this.pending;
            if (pending3 != null) {
                KeyInfo keyInfo3 = new KeyInfo(key, -1, m14954M0(currentGroup), -1, 0);
                pending3.m15359i(keyInfo3, this.nodeIndex - pending3.getStartIndex());
                pending3.m15358h(keyInfo3);
            }
            m15006z0(z2, null);
            return;
        }
        if (kind != companion.m15245b()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.pending == null) {
            int iM15570n2 = this.reader.m15570n();
            if (z3) {
                this.pending = new Pending(this.reader.m15564h(), this.nodeIndex);
            } else {
                this.pending = new Pending(this.reader.m15564h(), this.nodeIndex);
            }
        }
        pending2 = this.pending;
        if (pending2 != null) {
            KeyInfo keyInfoM15354d2 = pending2.m15354d(key, objectKey);
            if (z3) {
                this.reader.m15559c();
                this.inserting = true;
                this.providerCache = null;
                m15004y0();
                this.writer.m15739I();
                int currentGroup3 = this.writer.getCurrentGroup();
                if (z2) {
                    this.writer.m15775m1(key, Composer.INSTANCE.m14946a());
                } else if (data != null) {
                    SlotWriter slotWriter7 = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter7.m15769i1(key, objM14946a, data);
                } else {
                    SlotWriter slotWriter8 = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter8.m15772k1(key, objM14946a);
                }
                this.insertAnchor = this.writer.m15733E(currentGroup3);
                KeyInfo keyInfo4 = new KeyInfo(key, -1, m14954M0(currentGroup3), -1, 0);
                pending2.m15359i(keyInfo4, this.nodeIndex - pending2.getStartIndex());
                pending2.m15358h(keyInfo4);
                pending = new Pending(new ArrayList(), z2 ? 0 : this.nodeIndex);
            } else {
                this.reader.m15559c();
                this.inserting = true;
                this.providerCache = null;
                m15004y0();
                this.writer.m15739I();
                int currentGroup4 = this.writer.getCurrentGroup();
                if (z2) {
                    this.writer.m15775m1(key, Composer.INSTANCE.m14946a());
                } else if (data != null) {
                    SlotWriter slotWriter9 = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter9.m15769i1(key, objM14946a, data);
                } else {
                    SlotWriter slotWriter10 = this.writer;
                    if (objM14946a == null) {
                        objM14946a = Composer.INSTANCE.m14946a();
                    }
                    slotWriter10.m15772k1(key, objM14946a);
                }
                this.insertAnchor = this.writer.m15733E(currentGroup4);
                KeyInfo keyInfo5 = new KeyInfo(key, -1, m14954M0(currentGroup4), -1, 0);
                pending2.m15359i(keyInfo5, this.nodeIndex - pending2.getStartIndex());
                pending2.m15358h(keyInfo5);
                pending = new Pending(new ArrayList(), z2 ? 0 : this.nodeIndex);
            }
        }
        m15006z0(z2, pending);
    }

    /* JADX INFO: renamed from: m0 */
    private final int m14987m0(int group, int rGroupIndex, int recomposeGroup, int recomposeKey) {
        if (group == recomposeGroup) {
            return recomposeKey;
        }
        int iM14952J0 = m14952J0(this.reader, group);
        if (iM14952J0 == 126665345) {
            return iM14952J0;
        }
        int iM15551P = this.reader.m15551P(group);
        if (iM15551P != recomposeGroup) {
            recomposeKey = m14987m0(iM15551P, m14958U0(iM15551P), recomposeGroup, recomposeKey);
        }
        if (this.reader.m15544G(group)) {
            rGroupIndex = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(recomposeKey, 3) ^ iM14952J0, 3) ^ rGroupIndex;
    }

    /* JADX INFO: renamed from: m1 */
    private final void m14988m1(int key) {
        m14986l1(key, null, GroupKind.INSTANCE.m15244a(), null);
    }

    /* JADX INFO: renamed from: n0 */
    private final void m14989n0() {
        ComposerKt.m15076Q(this.writer.getClosed());
        m14950C0();
    }

    /* JADX INFO: renamed from: n1 */
    private final void m14990n1(int key, Object dataKey) {
        m14986l1(key, dataKey, GroupKind.INSTANCE.m15244a(), null);
    }

    /* JADX INFO: renamed from: o0 */
    private final PersistentCompositionLocalMap m14991o0() {
        PersistentCompositionLocalMap persistentCompositionLocalMap = this.providerCache;
        return persistentCompositionLocalMap != null ? persistentCompositionLocalMap : m14993p0(this.reader.getParent());
    }

    /* JADX INFO: renamed from: o1 */
    private final void m14992o1(boolean isNode, Object data) {
        if (isNode) {
            this.reader.m15557V();
            return;
        }
        if (data != null && this.reader.m15568l() != data) {
            this.changeListWriter.m15950Z(data);
        }
        this.reader.m15556U();
    }

    /* JADX INFO: renamed from: p0 */
    private final PersistentCompositionLocalMap m14993p0(int group) {
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.m15771k0(parent) == 202 && Intrinsics.m151739e(this.writer.m15773l0(parent), ComposerKt.m15060A())) {
                    Object objM15768i0 = this.writer.m15768i0(parent);
                    Intrinsics.m151742h(objM15768i0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) objM15768i0;
                    this.providerCache = persistentCompositionLocalMap2;
                    return persistentCompositionLocalMap2;
                }
                parent = this.writer.m15738H0(parent);
            }
        }
        if (this.reader.getGroupsSize() > 0) {
            while (group > 0) {
                if (this.reader.m15540C(group) == 202 && Intrinsics.m151739e(this.reader.m15541D(group), ComposerKt.m15060A())) {
                    IntMap intMap = this.providerUpdates;
                    if (intMap == null || (persistentCompositionLocalMap = (PersistentCompositionLocalMap) intMap.m16055a(group)) == null) {
                        Object objM15582z = this.reader.m15582z(group);
                        Intrinsics.m151742h(objM15582z, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        persistentCompositionLocalMap = (PersistentCompositionLocalMap) objM15582z;
                    }
                    this.providerCache = persistentCompositionLocalMap;
                    return persistentCompositionLocalMap;
                }
                group = this.reader.m15551P(group);
            }
        }
        PersistentCompositionLocalMap persistentCompositionLocalMap3 = this.parentProvider;
        this.providerCache = persistentCompositionLocalMap3;
        return persistentCompositionLocalMap3;
    }

    /* JADX INFO: renamed from: q1 */
    private final void m14994q1() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.m15606z();
        m14988m1(100);
        this.parentContext.mo15051s();
        this.parentProvider = this.parentContext.mo15039g();
        this.providersInvalidStack.m15265j(ComposerKt.m15094p(this.providersInvalid));
        this.providersInvalid = mo14935p(this.parentProvider);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.getCollectingSourceInformation();
        }
        Set set = (Set) CompositionLocalMapKt.m15181b(this.parentProvider, InspectionTablesKt.m16897a());
        if (set != null) {
            set.add(this.slotTable);
            this.parentContext.mo15048p(set);
        }
        m14988m1(this.parentContext.getCompoundHashKey());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX INFO: renamed from: s0 */
    private final void m14995s0(ScopeMap invalidationsRequested, Function2 content) {
        long[] jArr;
        int i3;
        if (this.isComposing) {
            ComposerKt.m15097s("Reentrant composition is not supported");
        }
        Object objM15871a = Trace.f25157a.m15871a("Compose:recompose");
        try {
            this.compositionToken = SnapshotKt.m16712H().getId();
            this.providerUpdates = null;
            MutableScatterMap map = invalidationsRequested.getMap();
            Object[] objArr = map.keys;
            Object[] objArr2 = map.values;
            long[] jArr2 = map.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j3 = jArr2[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j3 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr[i7];
                                Object obj2 = objArr2[i7];
                                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                Anchor anchor = ((RecomposeScopeImpl) obj).getAnchor();
                                if (anchor != null) {
                                    int location = anchor.getLocation();
                                    List list = this.invalidations;
                                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                                    if (obj2 == ScopeInvalidated.f25010a) {
                                        obj2 = null;
                                    }
                                    list.add(new Invalidation(recomposeScopeImpl, location, obj2));
                                }
                            }
                            j3 >>= 8;
                            i6++;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        i3 = 1;
                        if (i5 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        i3 = 1;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4 += i3;
                    jArr2 = jArr;
                }
            }
            CollectionsKt.m151059D(this.invalidations, ComposerKt.f24674h);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                m14994q1();
                Object objM15015P0 = m15015P0();
                if (objM15015P0 != content && content != null) {
                    m15029x1(content);
                }
                ComposerImpl$derivedStateObserver$1 composerImpl$derivedStateObserver$1 = this.derivedStateObserver;
                MutableVector mutableVectorM15820c = SnapshotStateKt.m15820c();
                try {
                    mutableVectorM15820c.m16059b(composerImpl$derivedStateObserver$1);
                    if (content != null) {
                        m14990n1(200, ComposerKt.m15061B());
                        ActualJvm_jvmKt.m14854d(this, content);
                        m15000v0();
                    } else if ((!this.forciblyRecompose && !this.providersInvalid) || objM15015P0 == null || Intrinsics.m151739e(objM15015P0, Composer.INSTANCE.m14946a())) {
                        m15021i1();
                    } else {
                        m14990n1(200, ComposerKt.m15061B());
                        ActualJvm_jvmKt.m14854d(this, (Function2) TypeIntrinsics.m151802f(objM15015P0, 2));
                        m15000v0();
                    }
                    mutableVectorM15820c.m16079v(mutableVectorM15820c.getSize() - 1);
                    m15003x0();
                    this.isComposing = false;
                    this.invalidations.clear();
                    m14989n0();
                    Unit unit = Unit.f175455a;
                    Trace.f25157a.m15872b(objM15871a);
                } catch (Throwable th) {
                    mutableVectorM15820c.m16079v(mutableVectorM15820c.getSize() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.isComposing = false;
                this.invalidations.clear();
                m14959W();
                m14989n0();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.f25157a.m15872b(objM15871a);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: t0 */
    private final void m14996t0(int group, int nearestCommonRoot) {
        if (group <= 0 || group == nearestCommonRoot) {
            return;
        }
        m14996t0(this.reader.m15551P(group), nearestCommonRoot);
        if (this.reader.m15547J(group)) {
            this.changeListWriter.m15973w(m14956R0(this.reader, group));
        }
    }

    /* JADX INFO: renamed from: t1 */
    private final void m14997t1(int group, int count) {
        if (m15005y1(group) != count) {
            if (group < 0) {
                MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap(0, 1, null);
                    this.nodeCountVirtualOverrides = mutableIntIntMap;
                }
                mutableIntIntMap.m2376q(group, count);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                iArr = new int[this.reader.getGroupsSize()];
                ArraysKt.m150846A(iArr, -1, 0, 0, 6, null);
                this.nodeCountOverrides = iArr;
            }
            iArr[group] = count;
        }
    }

    /* JADX INFO: renamed from: u0 */
    private final void m14998u0(boolean isNode) {
        int iOrdinal;
        Set set;
        int iOrdinal2;
        int iM15262g = this.parentStateStack.m15262g() - 1;
        if (getInserting()) {
            int parent = this.writer.getParent();
            int iM15771k0 = this.writer.m15771k0(parent);
            Object objM15773l0 = this.writer.m15773l0(parent);
            Object objM15768i0 = this.writer.m15768i0(parent);
            if (objM15773l0 != null) {
                iOrdinal2 = (objM15773l0 instanceof Enum ? ((Enum) objM15773l0).ordinal() : objM15773l0.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objM15768i0 == null || iM15771k0 != 207 || Intrinsics.m151739e(objM15768i0, Composer.INSTANCE.m14946a())) {
                iOrdinal2 = Integer.rotateRight(iM15262g ^ getCompoundKeyHash(), 3) ^ iM15771k0;
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(iM15262g ^ getCompoundKeyHash(), 3) ^ objM15768i0.hashCode(), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(iOrdinal2, 3);
        } else {
            int parent2 = this.reader.getParent();
            int iM15540C = this.reader.m15540C(parent2);
            Object objM15541D = this.reader.m15541D(parent2);
            Object objM15582z = this.reader.m15582z(parent2);
            if (objM15541D != null) {
                iOrdinal = (objM15541D instanceof Enum ? ((Enum) objM15541D).ordinal() : objM15541D.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objM15582z == null || iM15540C != 207 || Intrinsics.m151739e(objM15582z, Composer.INSTANCE.m14946a())) {
                iOrdinal = Integer.rotateRight(iM15262g ^ getCompoundKeyHash(), 3) ^ iM15540C;
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(iM15262g ^ getCompoundKeyHash(), 3) ^ objM15582z.hashCode(), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(iOrdinal, 3);
        }
        int i3 = this.groupNodeCount;
        Pending pending = this.pending;
        if (pending != null && pending.getKeyInfos().size() > 0) {
            List keyInfos = pending.getKeyInfos();
            List usedKeys = pending.getUsedKeys();
            Set setM16609e = ListUtilsKt.m16609e(usedKeys);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = usedKeys.size();
            int size2 = keyInfos.size();
            int i4 = 0;
            int i5 = 0;
            int iM15365o = 0;
            while (i4 < size2) {
                KeyInfo keyInfo = (KeyInfo) keyInfos.get(i4);
                if (setM16609e.contains(keyInfo)) {
                    set = setM16609e;
                    if (!linkedHashSet.contains(keyInfo)) {
                        if (i5 < size) {
                            KeyInfo keyInfo2 = (KeyInfo) usedKeys.get(i5);
                            if (keyInfo2 != keyInfo) {
                                int iM15357g = pending.m15357g(keyInfo2);
                                linkedHashSet.add(keyInfo2);
                                if (iM15357g != iM15365o) {
                                    int iM15365o2 = pending.m15365o(keyInfo2);
                                    this.changeListWriter.m15974x(pending.getStartIndex() + iM15357g, iM15365o + pending.getStartIndex(), iM15365o2);
                                    pending.m15360j(iM15357g, iM15365o, iM15365o2);
                                }
                            } else {
                                i4++;
                            }
                            i5++;
                            iM15365o += pending.m15365o(keyInfo2);
                            setM16609e = set;
                            usedKeys = usedKeys;
                        }
                    }
                    setM16609e = set;
                } else {
                    this.changeListWriter.m15941Q(pending.m15357g(keyInfo) + pending.getStartIndex(), keyInfo.getNodes());
                    pending.m15364n(keyInfo.getLocation(), 0);
                    this.changeListWriter.m15975y(keyInfo.getLocation());
                    this.reader.m15552Q(keyInfo.getLocation());
                    m14966Z0();
                    this.reader.m15554S();
                    set = setM16609e;
                    ComposerKt.m15075P(this.invalidations, keyInfo.getLocation(), keyInfo.getLocation() + this.reader.m15542E(keyInfo.getLocation()));
                }
                i4++;
                setM16609e = set;
            }
            this.changeListWriter.m15962i();
            if (keyInfos.size() > 0) {
                this.changeListWriter.m15975y(this.reader.m15569m());
                this.reader.m15555T();
            }
        }
        int i6 = this.nodeIndex;
        while (!this.reader.m15545H()) {
            int current = this.reader.getCurrent();
            m14966Z0();
            this.changeListWriter.m15941Q(i6, this.reader.m15554S());
            ComposerKt.m15075P(this.invalidations, current, this.reader.getCurrent());
        }
        boolean inserting = getInserting();
        if (inserting) {
            if (isNode) {
                this.insertFixups.m15979d();
                i3 = 1;
            }
            this.reader.m15562f();
            int parent3 = this.writer.getParent();
            this.writer.m15743T();
            if (!this.reader.m15576t()) {
                int iM14954M0 = m14954M0(parent3);
                this.writer.m15744U();
                this.writer.m15740L(true);
                m14968a1(this.insertAnchor);
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    m14997t1(iM14954M0, 0);
                    m14999u1(iM14954M0, i3);
                }
            }
        } else {
            if (isNode) {
                this.changeListWriter.m15935A();
            }
            int iM15579w = this.reader.m15579w();
            if (iM15579w > 0) {
                this.changeListWriter.m15948X(iM15579w);
            }
            this.changeListWriter.m15960g();
            int parent4 = this.reader.getParent();
            if (i3 != m15005y1(parent4)) {
                m14999u1(parent4, i3);
            }
            if (isNode) {
                i3 = 1;
            }
            this.reader.m15563g();
            this.changeListWriter.m15962i();
        }
        m14947A0(i3, inserting);
    }

    /* JADX INFO: renamed from: u1 */
    private final void m14999u1(int group, int newCount) {
        int iM15005y1 = m15005y1(group);
        if (iM15005y1 != newCount) {
            int i3 = newCount - iM15005y1;
            int iM15862b = this.pendingStack.m15862b() - 1;
            while (group != -1) {
                int iM15005y2 = m15005y1(group) + i3;
                m14997t1(group, iM15005y2);
                for (int i4 = iM15862b; -1 < i4; i4--) {
                    Pending pending = (Pending) this.pendingStack.m15866f(i4);
                    if (pending != null && pending.m15364n(group, iM15005y2)) {
                        iM15862b = i4 - 1;
                        break;
                    }
                }
                if (group < 0) {
                    group = this.reader.getParent();
                } else if (this.reader.m15547J(group)) {
                    return;
                } else {
                    group = this.reader.m15551P(group);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final void m15000v0() {
        m14998u0(false);
    }

    /* JADX INFO: renamed from: v1 */
    private final PersistentCompositionLocalMap m15001v1(PersistentCompositionLocalMap parentScope, PersistentCompositionLocalMap currentProviders) {
        PersistentCompositionLocalMap.Builder builderMo16217p = parentScope.mo16217p();
        builderMo16217p.putAll(currentProviders);
        PersistentCompositionLocalMap persistentCompositionLocalMapBuild = builderMo16217p.build();
        m14990n1(204, ComposerKt.m15064E());
        m15002w1(persistentCompositionLocalMapBuild);
        m15002w1(currentProviders);
        m15000v0();
        return persistentCompositionLocalMapBuild;
    }

    /* JADX INFO: renamed from: w1 */
    private final void m15002w1(Object value) {
        m15015P0();
        m15029x1(value);
    }

    /* JADX INFO: renamed from: x0 */
    private final void m15003x0() {
        m15000v0();
        this.parentContext.mo15035c();
        m15000v0();
        this.changeListWriter.m15964k();
        m14949B0();
        this.reader.m15560d();
        this.forciblyRecompose = false;
        this.providersInvalid = ComposerKt.m15093o(this.providersInvalidStack.m15264i());
    }

    /* JADX INFO: renamed from: y0 */
    private final void m15004y0() {
        if (this.writer.getClosed()) {
            SlotWriter slotWriterM15584A = this.insertTable.m15584A();
            this.writer = slotWriterM15584A;
            slotWriterM15584A.m15753Z0();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
    }

    /* JADX INFO: renamed from: y1 */
    private final int m15005y1(int group) {
        int i3;
        if (group >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i3 = iArr[group]) < 0) ? this.reader.m15550N(group) : i3;
        }
        MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
        if (mutableIntIntMap == null || !mutableIntIntMap.m2246a(group)) {
            return 0;
        }
        return mutableIntIntMap.m2248c(group);
    }

    /* JADX INFO: renamed from: z0 */
    private final void m15006z0(boolean isNode, Pending newPending) {
        this.pendingStack.m15868h(this.pending);
        this.pending = newPending;
        this.parentStateStack.m15265j(this.groupNodeCount);
        this.parentStateStack.m15265j(this.rGroupIndex);
        this.parentStateStack.m15265j(this.nodeIndex);
        if (isNode) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    /* JADX INFO: renamed from: z1 */
    private final void m15007z1() {
        if (!this.nodeExpected) {
            ComposerKt.m15097s("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: A */
    public ScopeUpdateScope mo14898A() {
        Anchor anchorM15558a;
        Function1 function1M15412h;
        RecomposeScopeImpl recomposeScopeImpl = null;
        RecomposeScopeImpl recomposeScopeImpl2 = this.invalidateStack.m15864d() ? (RecomposeScopeImpl) this.invalidateStack.m15867g() : null;
        if (recomposeScopeImpl2 != null) {
            recomposeScopeImpl2.m15406E(false);
        }
        if (recomposeScopeImpl2 != null && (function1M15412h = recomposeScopeImpl2.m15412h(this.compositionToken)) != null) {
            this.changeListWriter.m15959f(function1M15412h, getComposition());
        }
        if (recomposeScopeImpl2 != null && !recomposeScopeImpl2.m15419p() && (recomposeScopeImpl2.m15420q() || this.forceRecomposeScopes)) {
            if (recomposeScopeImpl2.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    anchorM15558a = slotWriter.m15733E(slotWriter.getParent());
                } else {
                    SlotReader slotReader = this.reader;
                    anchorM15558a = slotReader.m15558a(slotReader.getParent());
                }
                recomposeScopeImpl2.m15402A(anchorM15558a);
            }
            recomposeScopeImpl2.m15404C(false);
            recomposeScopeImpl = recomposeScopeImpl2;
        }
        m14998u0(false);
        return recomposeScopeImpl;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: B */
    public void mo14899B() {
        m14986l1(125, null, GroupKind.INSTANCE.m15245b(), null);
        this.nodeExpected = true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: C */
    public Object mo14900C(CompositionLocal key) {
        return CompositionLocalMapKt.m15181b(m14991o0(), key);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: D */
    public CoroutineContext mo14901D() {
        return this.parentContext.getEffectCoroutineContext();
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m15008D0() {
        return this.childrenComposing > 0;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: E */
    public void mo14902E(Object value) {
        m15027s1(value);
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public ControlledComposition getComposition() {
        return this.composition;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: F */
    public void mo14903F() {
        m15000v0();
        RecomposeScopeImpl recomposeScopeImplM15010F0 = m15010F0();
        if (recomposeScopeImplM15010F0 == null || !recomposeScopeImplM15010F0.m15420q()) {
            return;
        }
        recomposeScopeImplM15010F0.m15403B(true);
    }

    /* JADX INFO: renamed from: F0 */
    public final RecomposeScopeImpl m15010F0() {
        Stack stack = this.invalidateStack;
        if (this.childrenComposing == 0 && stack.m15864d()) {
            return (RecomposeScopeImpl) stack.m15865e();
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: G */
    public void mo14904G(MovableContent value, Object parameter) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        m14955N0(value, m14991o0(), parameter, false);
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final ChangeList getDeferredChanges() {
        return this.deferredChanges;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: H */
    public void mo14905H() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.m15594h();
        this.insertTable.m15594h();
        this.writer.m15790y1();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: I */
    public RecomposeScope mo14906I() {
        return m15010F0();
    }

    /* JADX INFO: renamed from: I0, reason: from getter */
    public final SlotReader getReader() {
        return this.reader;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: J */
    public void mo14907J() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        m14998u0(false);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: K */
    public void mo14908K(int key) {
        m14986l1(key, null, GroupKind.INSTANCE.m15244a(), null);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: L */
    public Object mo14909L() {
        return m15016Q0();
    }

    /* JADX INFO: renamed from: L0 */
    public void m15013L0(List references) {
        try {
            m14953K0(references);
            m14982j0();
        } catch (Throwable th) {
            m14959W();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: M */
    public CompositionData mo14910M() {
        return this.slotTable;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: N */
    public boolean mo14911N(Object value) {
        if (m15015P0() == value) {
            return false;
        }
        m15029x1(value);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: O */
    public void mo14912O() {
        m14986l1(-127, null, GroupKind.INSTANCE.m15244a(), null);
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public final boolean getIsComposing() {
        return this.isComposing;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: P */
    public void mo14913P(int key, Object dataKey) {
        m14986l1(key, dataKey, GroupKind.INSTANCE.m15244a(), null);
    }

    /* JADX INFO: renamed from: P0 */
    public final Object m15015P0() {
        if (getInserting()) {
            m14948A1();
            return Composer.INSTANCE.m14946a();
        }
        Object objM15548K = this.reader.m15548K();
        return (!this.reusing || (objM15548K instanceof ReusableRememberObserver)) ? objM15548K : Composer.INSTANCE.m14946a();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: Q */
    public void mo14914Q(ProvidedValue value) {
        ValueHolder valueHolder;
        PersistentCompositionLocalMap persistentCompositionLocalMapM14991o0 = m14991o0();
        m14990n1(InterfaceC13347c3.c.b.INSTANCE_LOAD, ComposerKt.m15063D());
        Object objMo14909L = mo14909L();
        if (Intrinsics.m151739e(objMo14909L, Composer.INSTANCE.m14946a())) {
            valueHolder = null;
        } else {
            Intrinsics.m151742h(objMo14909L, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            valueHolder = (ValueHolder) objMo14909L;
        }
        CompositionLocal compositionLocal = value.getCompositionLocal();
        Intrinsics.m151742h(compositionLocal, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        ValueHolder valueHolderMo15165b = compositionLocal.mo15165b(value, valueHolder);
        boolean zM151739e = Intrinsics.m151739e(valueHolderMo15165b, valueHolder);
        if (!zM151739e) {
            mo14902E(valueHolderMo15165b);
        }
        boolean z2 = true;
        boolean z3 = false;
        if (getInserting()) {
            if (value.getCanOverride() || !CompositionLocalMapKt.m15180a(persistentCompositionLocalMapM14991o0, compositionLocal)) {
                persistentCompositionLocalMapM14991o0 = persistentCompositionLocalMapM14991o0.mo15367e(compositionLocal, valueHolderMo15165b);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader slotReader = this.reader;
            Object objM15582z = slotReader.m15582z(slotReader.getCurrent());
            Intrinsics.m151742h(objM15582z, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) objM15582z;
            persistentCompositionLocalMapM14991o0 = (!(mo14921b() && zM151739e) && (value.getCanOverride() || !CompositionLocalMapKt.m15180a(persistentCompositionLocalMapM14991o0, compositionLocal))) ? persistentCompositionLocalMapM14991o0.mo15367e(compositionLocal, valueHolderMo15165b) : persistentCompositionLocalMap;
            if (!this.reusing && persistentCompositionLocalMap == persistentCompositionLocalMapM14991o0) {
                z2 = false;
            }
            z3 = z2;
        }
        if (z3 && !getInserting()) {
            m14970b1(persistentCompositionLocalMapM14991o0);
        }
        this.providersInvalidStack.m15265j(ComposerKt.m15094p(this.providersInvalid));
        this.providersInvalid = z3;
        this.providerCache = persistentCompositionLocalMapM14991o0;
        m14986l1(InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, ComposerKt.m15060A(), GroupKind.INSTANCE.m15244a(), persistentCompositionLocalMapM14991o0);
    }

    /* JADX INFO: renamed from: Q0 */
    public final Object m15016Q0() {
        if (getInserting()) {
            m14948A1();
            return Composer.INSTANCE.m14946a();
        }
        Object objM15548K = this.reader.m15548K();
        if (!this.reusing || (objM15548K instanceof ReusableRememberObserver)) {
            return objM15548K instanceof RememberObserverHolder ? ((RememberObserverHolder) objM15548K).getWrapped() : objM15548K;
        }
        return Composer.INSTANCE.m14946a();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: R */
    public void mo14915R(Function0 factory) {
        m15007z1();
        if (!getInserting()) {
            ComposerKt.m15097s("createNode() can only be called when inserting");
        }
        int iM15260e = this.parentStateStack.m15260e();
        SlotWriter slotWriter = this.writer;
        Anchor anchorM15733E = slotWriter.m15733E(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.m15978c(factory, iM15260e, anchorM15733E);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: S */
    public void mo14916S() {
        m15000v0();
        m15000v0();
        this.providersInvalid = ComposerKt.m15093o(this.providersInvalidStack.m15264i());
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: T, reason: from getter */
    public int getCompoundKeyHash() {
        return this.compoundKeyHash;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m15017T0(Function0 block) {
        if (this.isComposing) {
            ComposerKt.m15097s("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            block.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: U */
    public void mo14918U() {
        m15000v0();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: V */
    public void mo14919V() {
        m15000v0();
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m15018V0(ScopeMap invalidationsRequested) {
        if (!this.changes.m15900e()) {
            ComposerKt.m15097s("Expected applyChanges() to have been called");
        }
        if (invalidationsRequested.m16100f() <= 0 && this.invalidations.isEmpty() && !this.forciblyRecompose) {
            return false;
        }
        m14995s0(invalidationsRequested, null);
        return this.changes.m15901f();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: a */
    public void mo14920a(boolean changed) {
        if (!(this.groupNodeCount == 0)) {
            ComposerKt.m15097s("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!changed) {
            m14985k1();
            return;
        }
        int current = this.reader.getCurrent();
        int end = this.reader.getEnd();
        this.changeListWriter.m15957d();
        ComposerKt.m15075P(this.invalidations, current, end);
        this.reader.m15555T();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: b */
    public boolean mo14921b() {
        RecomposeScopeImpl recomposeScopeImplM15010F0;
        return (getInserting() || this.reusing || this.providersInvalid || (recomposeScopeImplM15010F0 = m15010F0()) == null || recomposeScopeImplM15010F0.m15418n() || this.forciblyRecompose) ? false : true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: c */
    public void mo14922c(Object value, Function2 block) {
        if (getInserting()) {
            this.insertFixups.m15983h(value, block);
        } else {
            this.changeListWriter.m15952a0(value, block);
        }
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: d */
    public CompositionLocalMap mo14923d() {
        return m14991o0();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: e */
    public void mo14924e() {
        m15007z1();
        if (getInserting()) {
            ComposerKt.m15097s("useNode() called while inserting");
        }
        Object objM14951H0 = m14951H0(this.reader);
        this.changeListWriter.m15973w(objM14951H0);
        if (this.reusing && (objM14951H0 instanceof ComposeNodeLifecycleCallback)) {
            this.changeListWriter.m15956c0(objM14951H0);
        }
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: f */
    public void mo14925f() {
        m15000v0();
        m15000v0();
        this.providersInvalid = ComposerKt.m15093o(this.providersInvalidStack.m15264i());
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: g */
    public void mo14926g() {
        m14998u0(true);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: h */
    public void mo14927h(Function0 effect) {
        this.changeListWriter.m15946V(effect);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m15019h1(SlotReader slotReader) {
        this.reader = slotReader;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: i */
    public void mo14928i() {
        m14986l1(125, null, GroupKind.INSTANCE.m15246c(), null);
        this.nodeExpected = true;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m15020i0() {
        this.providerUpdates = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
    /* JADX INFO: renamed from: i1 */
    public void m15021i1() {
        int iRotateLeft;
        int iHashCode;
        int iRotateRight;
        if (this.invalidations.isEmpty()) {
            m14983j1();
            return;
        }
        SlotReader slotReader = this.reader;
        int iM15570n = slotReader.m15570n();
        Object objM15571o = slotReader.m15571o();
        Object objM15568l = slotReader.m15568l();
        int i3 = this.rGroupIndex;
        if (objM15571o == null) {
            if (objM15568l == null || iM15570n != 207 || Intrinsics.m151739e(objM15568l, Composer.INSTANCE.m14946a())) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ iM15570n, 3) ^ i3;
            } else {
                this.compoundKeyHash = Integer.rotateLeft(objM15568l.hashCode() ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3) ^ i3;
            }
            m14992o1(slotReader.m15546I(), null);
            m14964Y0();
            slotReader.m15563g();
            if (objM15571o != null) {
                if (objM15571o instanceof Enum) {
                    iHashCode = ((Enum) objM15571o).ordinal();
                } else {
                    iHashCode = objM15571o.hashCode();
                }
                iRotateRight = iHashCode ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else {
                if (objM15568l == null && iM15570n == 207 && !Intrinsics.m151739e(objM15568l, Composer.INSTANCE.m14946a())) {
                    this.compoundKeyHash = Integer.rotateRight(objM15568l.hashCode() ^ Integer.rotateRight(getCompoundKeyHash() ^ i3, 3), 3);
                    return;
                }
                iRotateRight = Integer.rotateRight(getCompoundKeyHash() ^ i3, 3) ^ iM15570n;
            }
            this.compoundKeyHash = Integer.rotateRight(iRotateRight, 3);
        }
        iRotateLeft = Integer.rotateLeft((objM15571o instanceof Enum ? ((Enum) objM15571o).ordinal() : objM15571o.hashCode()) ^ Integer.rotateLeft(getCompoundKeyHash(), 3), 3);
        this.compoundKeyHash = iRotateLeft;
        m14992o1(slotReader.m15546I(), null);
        m14964Y0();
        slotReader.m15563g();
        if (objM15571o != null) {
            if (objM15568l == null) {
            }
            iRotateRight = Integer.rotateRight(getCompoundKeyHash() ^ i3, 3) ^ iM15570n;
        } else {
            if (objM15571o instanceof Enum) {
                iHashCode = ((Enum) objM15571o).ordinal();
            } else {
                iHashCode = objM15571o.hashCode();
            }
            iRotateRight = iHashCode ^ Integer.rotateRight(getCompoundKeyHash(), 3);
        }
        this.compoundKeyHash = Integer.rotateRight(iRotateRight, 3);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: j */
    public void mo14929j(int key, Object dataKey) {
        if (!getInserting() && this.reader.m15570n() == key && !Intrinsics.m151739e(this.reader.m15568l(), dataKey) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrent();
            this.reusing = true;
        }
        m14986l1(key, null, GroupKind.INSTANCE.m15244a(), dataKey);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: k */
    public void mo14930k() {
        if (!(this.groupNodeCount == 0)) {
            ComposerKt.m15097s("No nodes can be emitted before calling skipAndEndGroup");
        }
        RecomposeScopeImpl recomposeScopeImplM15010F0 = m15010F0();
        if (recomposeScopeImplM15010F0 != null) {
            recomposeScopeImplM15010F0.m15429z();
        }
        if (this.invalidations.isEmpty()) {
            m14985k1();
        } else {
            m14964Y0();
        }
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: l */
    public boolean mo14931l() {
        if (!mo14921b() || this.providersInvalid) {
            return true;
        }
        RecomposeScopeImpl recomposeScopeImplM15010F0 = m15010F0();
        return recomposeScopeImplM15010F0 != null && recomposeScopeImplM15010F0.m15416l();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m15022l0(ScopeMap invalidationsRequested, Function2 content) {
        if (!this.changes.m15900e()) {
            ComposerKt.m15097s("Expected applyChanges() to have been called");
        }
        m14995s0(invalidationsRequested, content);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: m */
    public void mo14932m(RecomposeScope scope) {
        RecomposeScopeImpl recomposeScopeImpl = scope instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) scope : null;
        if (recomposeScopeImpl == null) {
            return;
        }
        recomposeScopeImpl.m15407H(true);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: n */
    public void mo14933n() {
        m15000v0();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: o */
    public CompositionContext mo14934o() {
        m14990n1(InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, ComposerKt.m15065F());
        if (getInserting()) {
            SlotWriter.m15721v0(this.writer, 0, 1, null);
        }
        Object objM15015P0 = m15015P0();
        CompositionContextHolder compositionContextHolder = objM15015P0 instanceof CompositionContextHolder ? (CompositionContextHolder) objM15015P0 : null;
        if (compositionContextHolder == null) {
            int compoundKeyHash = getCompoundKeyHash();
            boolean z2 = this.forceRecomposeScopes;
            boolean z3 = this.sourceMarkersEnabled;
            ControlledComposition composition = getComposition();
            CompositionImpl compositionImpl = composition instanceof CompositionImpl ? (CompositionImpl) composition : null;
            compositionContextHolder = new CompositionContextHolder(new CompositionContextImpl(compoundKeyHash, z2, z3, compositionImpl != null ? compositionImpl.getObserverHolder() : null));
            m15029x1(compositionContextHolder);
        }
        compositionContextHolder.getRef().m15056z(m14991o0());
        m15000v0();
        return compositionContextHolder.getRef();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: p */
    public boolean mo14935p(Object value) {
        if (Intrinsics.m151739e(m15015P0(), value)) {
            return false;
        }
        m15029x1(value);
        return true;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m15023p1() {
        this.reusingGroup = 100;
        this.reusing = true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: q */
    public void mo14936q(int key) {
        if (this.pending != null) {
            m14986l1(key, null, GroupKind.INSTANCE.m15244a(), null);
            return;
        }
        m14948A1();
        this.compoundKeyHash = this.rGroupIndex ^ Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ key, 3);
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        if (getInserting()) {
            slotReader.m15559c();
            this.writer.m15772k1(key, Composer.INSTANCE.m14946a());
            m15006z0(false, null);
            return;
        }
        if (slotReader.m15570n() == key && !slotReader.m15575s()) {
            slotReader.m15556U();
            m15006z0(false, null);
            return;
        }
        if (!slotReader.m15545H()) {
            int i3 = this.nodeIndex;
            int current = slotReader.getCurrent();
            m14966Z0();
            this.changeListWriter.m15941Q(i3, slotReader.m15554S());
            ComposerKt.m15075P(this.invalidations, current, slotReader.getCurrent());
        }
        slotReader.m15559c();
        this.inserting = true;
        this.providerCache = null;
        m15004y0();
        SlotWriter slotWriter = this.writer;
        slotWriter.m15739I();
        int currentGroup = slotWriter.getCurrentGroup();
        slotWriter.m15772k1(key, Composer.INSTANCE.m14946a());
        this.insertAnchor = slotWriter.m15733E(currentGroup);
        m15006z0(false, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m15024q0() {
        this.invalidateStack.m15861a();
        this.invalidations.clear();
        this.changes.m15897b();
        this.providerUpdates = null;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: r */
    public void mo14937r(ProvidedValue[] values) {
        PersistentCompositionLocalMap persistentCompositionLocalMapM15001v1;
        PersistentCompositionLocalMap persistentCompositionLocalMapM14991o0 = m14991o0();
        m14990n1(InterfaceC13347c3.c.b.INSTANCE_LOAD, ComposerKt.m15063D());
        boolean z2 = true;
        boolean z3 = false;
        if (getInserting()) {
            persistentCompositionLocalMapM15001v1 = m15001v1(persistentCompositionLocalMapM14991o0, CompositionLocalMapKt.m15183d(values, persistentCompositionLocalMapM14991o0, null, 4, null));
            this.writerHasAProvider = true;
        } else {
            Object objM15538A = this.reader.m15538A(0);
            Intrinsics.m151742h(objM15538A, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) objM15538A;
            Object objM15538A2 = this.reader.m15538A(1);
            Intrinsics.m151742h(objM15538A2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) objM15538A2;
            PersistentCompositionLocalMap persistentCompositionLocalMapM15182c = CompositionLocalMapKt.m15182c(values, persistentCompositionLocalMapM14991o0, persistentCompositionLocalMap2);
            if (mo14921b() && !this.reusing && Intrinsics.m151739e(persistentCompositionLocalMap2, persistentCompositionLocalMapM15182c)) {
                m14983j1();
                persistentCompositionLocalMapM15001v1 = persistentCompositionLocalMap;
            } else {
                persistentCompositionLocalMapM15001v1 = m15001v1(persistentCompositionLocalMapM14991o0, persistentCompositionLocalMapM15182c);
                if (!this.reusing && Intrinsics.m151739e(persistentCompositionLocalMapM15001v1, persistentCompositionLocalMap)) {
                    z2 = false;
                }
                z3 = z2;
            }
        }
        if (z3 && !getInserting()) {
            m14970b1(persistentCompositionLocalMapM15001v1);
        }
        this.providersInvalidStack.m15265j(ComposerKt.m15094p(this.providersInvalid));
        this.providersInvalid = z3;
        this.providerCache = persistentCompositionLocalMapM15001v1;
        m14986l1(InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, ComposerKt.m15060A(), GroupKind.INSTANCE.m15244a(), persistentCompositionLocalMapM15001v1);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m15025r0() {
        Object objM15871a = Trace.f25157a.m15871a("Compose:Composer.dispose");
        try {
            this.parentContext.mo15052t(this);
            m15024q0();
            getApplier().clear();
            this.isDisposed = true;
            Unit unit = Unit.f175455a;
        } finally {
            Trace.f25157a.m15872b(objM15871a);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m15026r1(RecomposeScopeImpl scope, Object instance) {
        Anchor anchor = scope.getAnchor();
        if (anchor == null) {
            return false;
        }
        int iM14858d = anchor.m14858d(this.reader.getCom.ironsource.nb.Q java.lang.String());
        if (!this.isComposing || iM14858d < this.reader.getCurrent()) {
            return false;
        }
        ComposerKt.m15066G(this.invalidations, iM14858d, scope, instance);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: s */
    public boolean mo14938s(boolean value) {
        Object objM15015P0 = m15015P0();
        if ((objM15015P0 instanceof Boolean) && value == ((Boolean) objM15015P0).booleanValue()) {
            return false;
        }
        m15029x1(Boolean.valueOf(value));
        return true;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m15027s1(Object value) {
        if (value instanceof RememberObserver) {
            if (getInserting()) {
                this.changeListWriter.m15939O((RememberObserver) value);
            }
            this.abandonSet.add(value);
            value = new RememberObserverHolder((RememberObserver) value, m14974d1());
        }
        m15029x1(value);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: t */
    public boolean mo14939t(float value) {
        Object objM15015P0 = m15015P0();
        if ((objM15015P0 instanceof Float) && value == ((Number) objM15015P0).floatValue()) {
            return false;
        }
        m15029x1(Float.valueOf(value));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: u */
    public boolean mo14940u(int value) {
        Object objM15015P0 = m15015P0();
        if ((objM15015P0 instanceof Integer) && value == ((Number) objM15015P0).intValue()) {
            return false;
        }
        m15029x1(Integer.valueOf(value));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: v */
    public boolean mo14941v(long value) {
        Object objM15015P0 = m15015P0();
        if ((objM15015P0 instanceof Long) && value == ((Number) objM15015P0).longValue()) {
            return false;
        }
        m15029x1(Long.valueOf(value));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: w */
    public boolean mo14942w(char value) {
        Object objM15015P0 = m15015P0();
        if ((objM15015P0 instanceof Character) && value == ((Character) objM15015P0).charValue()) {
            return false;
        }
        m15029x1(Character.valueOf(value));
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m15028w0() {
        if (!(!this.isComposing && this.reusingGroup == 100)) {
            PreconditionsKt.m15368a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: x, reason: from getter */
    public boolean getInserting() {
        return this.inserting;
    }

    /* JADX INFO: renamed from: x1 */
    public final void m15029x1(Object value) {
        if (getInserting()) {
            this.writer.m15781p1(value);
            return;
        }
        if (!this.reader.getHadNext()) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            SlotReader slotReader = this.reader;
            composerChangeListWriter.m15951a(slotReader.m15558a(slotReader.getParent()), value);
            return;
        }
        int iM15573q = this.reader.m15573q() - 1;
        if (!this.changeListWriter.m15968q()) {
            this.changeListWriter.m15954b0(value, iM15573q);
            return;
        }
        ComposerChangeListWriter composerChangeListWriter2 = this.changeListWriter;
        SlotReader slotReader2 = this.reader;
        composerChangeListWriter2.m15949Y(value, slotReader2.m15558a(slotReader2.getParent()), iM15573q);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: y */
    public Composer mo14944y(int key) {
        mo14936q(key);
        m14981h0();
        return this;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: z, reason: from getter */
    public Applier getApplier() {
        return this.applier;
    }
}
