package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0012\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b \u0010!JA\u0010&\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b&\u0010'JA\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J?\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010,\u001a\u00020\n2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070-H\u0002¢\u0006\u0004\b/\u00100JG\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b3\u00104JO\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0014\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060-H\u0002¢\u0006\u0004\b6\u00107J1\u00109\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b9\u0010:JI\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J]\u0010D\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bD\u0010EJW\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJm\u0010K\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u000e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010J\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010NJ;\u0010O\u001a\u0004\u0018\u00010\u00072\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010PJ?\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bR\u0010SJ1\u0010\u0001\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0001\u0010TJA\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bU\u0010SJ#\u0010X\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150VH\u0002¢\u0006\u0004\bX\u0010YJ1\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\bZ\u0010\u001cJ7\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b[\u0010\\J3\u0010_\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u0006\u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020;H\u0002¢\u0006\u0004\b_\u0010`JC\u0010b\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020;H\u0002¢\u0006\u0004\bb\u0010cJw\u0010g\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n2\u0006\u0010^\u001a\u00020;2\u0014\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060e2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060eH\u0002¢\u0006\u0004\bg\u0010hJG\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010i\u001a\u00028\u00002\u0006\u0010j\u001a\u00020;H\u0002¢\u0006\u0004\bk\u0010>J%\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060l2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0000¢\u0006\u0004\bo\u0010\u000fJ\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010r\u001a\u00020%2\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010vJ%\u0010t\u001a\u00020\u00152\u0006\u00108\u001a\u00020\n2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bt\u0010wJ\u0018\u0010x\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010yJ\u001d\u0010{\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\b{\u0010uJ!\u0010|\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V¢\u0006\u0004\b|\u0010YJ \u0010}\u001a\u00028\u00002\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u007fH\u0096\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00012\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0083\u0001\u0010nR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0088\u0001R%\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bM\u0010*\u001a\u0005\b\u0089\u0001\u0010\u000f\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008e\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b/\u0010\u008d\u0001R<\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u008f\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0088\u0001\u001a\u0005\b\u0091\u0001\u0010!R8\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u008f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0088\u0001\u001a\u0005\b\u0093\u0001\u0010!R&\u0010\u0010\u001a\u00020\n2\u0007\u0010\u008f\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\r\n\u0004\bo\u0010*\u001a\u0005\b\u0085\u0001\u0010\u000f¨\u0006\u0094\u0001"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "E", "Lkotlin/collections/AbstractMutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "vector", "", "", "vectorRoot", "vectorTail", "", "rootShift", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "U", "()I", "size", "c0", "(I)I", "a0", "buffer", "", "w", "([Ljava/lang/Object;)Z", "y", "([Ljava/lang/Object;)[Ljava/lang/Object;", "distance", "z", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "element", "B", "(Ljava/lang/Object;)[Ljava/lang/Object;", "A", "()[Ljava/lang/Object;", "root", "filledTail", "newTail", "", "H", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "tail", "shift", "I", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "bufferIndex", "", "sourceIterator", "g", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "rootSize", "buffers", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "buffersIterator", "F", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "index", "u", "([Ljava/lang/Object;ILjava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "elementCarry", TtmlNode.TAG_P, "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "", "elements", "rightShift", "nullBuffers", "nextBuffer", "o", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "startLeafIndex", "X", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "startBuffer", "startBufferSize", "Z", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "f", "(I)[Ljava/lang/Object;", "S", "([Ljava/lang/Object;III)Ljava/lang/Object;", "tailCarry", "R", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "([Ljava/lang/Object;II)V", "D", "Lkotlin/Function1;", "predicate", "N", "(Lkotlin/jvm/functions/Function1;)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "C", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "tailSize", "bufferRef", "O", "(Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)I", "bufferSize", "M", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)I", "toBufferSize", "", "recyclableBuffers", "L", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;Ljava/util/List;Ljava/util/List;)I", "e", "oldElementCarry", "V", "", "x", "(I)Ljava/util/ListIterator;", "j", "build", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/lang/Object;)V", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "removeAll", "P", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "c", "[Ljava/lang/Object;", "m", "setRootShift$runtime_release", "(I)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "ownership", "<set-?>", "h", CampaignEx.JSON_KEY_AD_K, "i", C13832nb.f102296q, "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PersistentVectorBuilder<E> extends AbstractMutableList<E> implements PersistentList.Builder<E> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private PersistentList vector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] vectorRoot;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object[] vectorTail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int rootShift;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private MutabilityOwnership ownership = new MutabilityOwnership();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Object[] root;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Object[] tail;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int size;

    public PersistentVectorBuilder(PersistentList persistentList, Object[] objArr, Object[] objArr2, int i3) {
        this.vector = persistentList;
        this.vectorRoot = objArr;
        this.vectorTail = objArr2;
        this.rootShift = i3;
        this.root = this.vectorRoot;
        this.tail = this.vectorTail;
        this.size = this.vector.size();
    }

    /* JADX INFO: renamed from: A */
    private final Object[] m16152A() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    /* JADX INFO: renamed from: B */
    private final Object[] m16153B(Object element) {
        Object[] objArr = new Object[33];
        objArr[0] = element;
        objArr[32] = this.ownership;
        return objArr;
    }

    /* JADX INFO: renamed from: C */
    private final Object[] m16154C(Object[] root, int index, int shift) {
        if (!(shift >= 0)) {
            PreconditionsKt.m15368a("shift should be positive");
        }
        if (shift == 0) {
            return root;
        }
        int iM16202a = UtilsKt.m16202a(index, shift);
        Object obj = root[iM16202a];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objM16154C = m16154C((Object[]) obj, index, shift - 5);
        if (iM16202a < 31) {
            int i3 = iM16202a + 1;
            if (root[i3] != null) {
                if (m16179w(root)) {
                    ArraysKt.m150888y(root, null, i3, 32);
                }
                root = ArraysKt.m150878o(root, m16152A(), 0, 0, i3);
            }
        }
        if (objM16154C == root[iM16202a]) {
            return root;
        }
        Object[] objArrM16181y = m16181y(root);
        objArrM16181y[iM16202a] = objM16154C;
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: D */
    private final Object[] m16155D(Object[] root, int shift, int rootSize, ObjectRef tailCarry) {
        Object[] objArrM16155D;
        int iM16202a = UtilsKt.m16202a(rootSize - 1, shift);
        if (shift == 5) {
            tailCarry.m16139b(root[iM16202a]);
            objArrM16155D = null;
        } else {
            Object obj = root[iM16202a];
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM16155D = m16155D((Object[]) obj, shift - 5, rootSize, tailCarry);
        }
        if (objArrM16155D == null && iM16202a == 0) {
            return null;
        }
        Object[] objArrM16181y = m16181y(root);
        objArrM16181y[iM16202a] = objArrM16155D;
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: E */
    private final void m16156E(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            this.root = null;
            if (root == null) {
                root = new Object[0];
            }
            this.tail = root;
            this.size = rootSize;
            this.rootShift = shift;
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Intrinsics.m151741g(root);
        Object[] objArrM16155D = m16155D(root, shift, rootSize, objectRef);
        Intrinsics.m151741g(objArrM16155D);
        Object value = objectRef.getValue();
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.tail = (Object[]) value;
        this.size = rootSize;
        if (objArrM16155D[1] == null) {
            this.root = (Object[]) objArrM16155D[0];
            this.rootShift = shift - 5;
        } else {
            this.root = objArrM16155D;
            this.rootShift = shift;
        }
    }

    /* JADX INFO: renamed from: F */
    private final Object[] m16157F(Object[] root, int rootSize, int shift, Iterator buffersIterator) {
        if (!buffersIterator.hasNext()) {
            PreconditionsKt.m15368a("invalid buffersIterator");
        }
        if (!(shift >= 0)) {
            PreconditionsKt.m15368a("negative shift");
        }
        if (shift == 0) {
            return (Object[]) buffersIterator.next();
        }
        Object[] objArrM16181y = m16181y(root);
        int iM16202a = UtilsKt.m16202a(rootSize, shift);
        int i3 = shift - 5;
        objArrM16181y[iM16202a] = m16157F((Object[]) objArrM16181y[iM16202a], rootSize, i3, buffersIterator);
        while (true) {
            iM16202a++;
            if (iM16202a >= 32 || !buffersIterator.hasNext()) {
                break;
            }
            objArrM16181y[iM16202a] = m16157F((Object[]) objArrM16181y[iM16202a], 0, i3, buffersIterator);
        }
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: G */
    private final Object[] m16158G(Object[] root, int rootSize, Object[][] buffers) {
        Iterator itM151696a = ArrayIteratorKt.m151696a(buffers);
        int i3 = rootSize >> 5;
        int i4 = this.rootShift;
        Object[] objArrM16157F = i3 < (1 << i4) ? m16157F(root, rootSize, i4, itM151696a) : m16181y(root);
        while (itM151696a.hasNext()) {
            this.rootShift += 5;
            objArrM16157F = m16153B(objArrM16157F);
            int i5 = this.rootShift;
            m16157F(objArrM16157F, 1 << i5, i5, itM151696a);
        }
        return objArrM16157F;
    }

    /* JADX INFO: renamed from: H */
    private final void m16159H(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i3 = this.rootShift;
        if (size > (1 << i3)) {
            this.root = m16160I(m16153B(root), filledTail, this.rootShift + 5);
            this.tail = newTail;
            this.rootShift += 5;
            this.size = size() + 1;
            return;
        }
        if (root == null) {
            this.root = filledTail;
            this.tail = newTail;
            this.size = size() + 1;
        } else {
            this.root = m16160I(root, filledTail, i3);
            this.tail = newTail;
            this.size = size() + 1;
        }
    }

    /* JADX INFO: renamed from: I */
    private final Object[] m16160I(Object[] root, Object[] tail, int shift) {
        int iM16202a = UtilsKt.m16202a(size() - 1, shift);
        Object[] objArrM16181y = m16181y(root);
        if (shift == 5) {
            objArrM16181y[iM16202a] = tail;
        } else {
            objArrM16181y[iM16202a] = m16160I((Object[]) objArrM16181y[iM16202a], tail, shift - 5);
        }
        return objArrM16181y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private final int m16161L(Function1 predicate, Object[] buffer, int bufferSize, int toBufferSize, ObjectRef bufferRef, List recyclableBuffers, List buffers) {
        if (m16179w(buffer)) {
            recyclableBuffers.add(buffer);
        }
        Object value = bufferRef.getValue();
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Object[] objArrM16152A = objArr;
        for (int i3 = 0; i3 < bufferSize; i3++) {
            Object obj = buffer[i3];
            if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (toBufferSize == 32) {
                    objArrM16152A = !recyclableBuffers.isEmpty() ? (Object[]) recyclableBuffers.remove(recyclableBuffers.size() - 1) : m16152A();
                    toBufferSize = 0;
                }
                objArrM16152A[toBufferSize] = obj;
                toBufferSize++;
            }
        }
        bufferRef.m16139b(objArrM16152A);
        if (objArr != bufferRef.getValue()) {
            buffers.add(objArr);
        }
        return toBufferSize;
    }

    /* JADX INFO: renamed from: M */
    private final int m16162M(Function1 predicate, Object[] buffer, int bufferSize, ObjectRef bufferRef) {
        Object[] objArrM16181y = buffer;
        int i3 = bufferSize;
        boolean z2 = false;
        for (int i4 = 0; i4 < bufferSize; i4++) {
            Object obj = buffer[i4];
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (!z2) {
                    objArrM16181y = m16181y(buffer);
                    z2 = true;
                    i3 = i4;
                }
            } else if (z2) {
                objArrM16181y[i3] = obj;
                i3++;
            }
        }
        bufferRef.m16139b(objArrM16181y);
        return i3;
    }

    /* JADX INFO: renamed from: N */
    private final boolean m16163N(Function1 predicate) {
        Object[] objArrM16157F;
        int iM16172a0 = m16172a0();
        ObjectRef objectRef = new ObjectRef(null);
        if (this.root == null) {
            return m16164O(predicate, iM16172a0, objectRef) != iM16172a0;
        }
        ListIterator listIteratorM16180x = m16180x(0);
        int iM16162M = 32;
        while (iM16162M == 32 && listIteratorM16180x.hasNext()) {
            iM16162M = m16162M(predicate, (Object[]) listIteratorM16180x.next(), 32, objectRef);
        }
        if (iM16162M == 32) {
            CommonFunctionsKt.m16441a(!listIteratorM16180x.hasNext());
            int iM16164O = m16164O(predicate, iM16172a0, objectRef);
            if (iM16164O == 0) {
                m16156E(this.root, size(), this.rootShift);
            }
            return iM16164O != iM16172a0;
        }
        int iPreviousIndex = listIteratorM16180x.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iM16161L = iM16162M;
        while (listIteratorM16180x.hasNext()) {
            iM16161L = m16161L(predicate, (Object[]) listIteratorM16180x.next(), 32, iM16161L, objectRef, arrayList2, arrayList);
            iPreviousIndex = iPreviousIndex;
        }
        int i3 = iPreviousIndex;
        int iM16161L2 = m16161L(predicate, this.tail, iM16172a0, iM16161L, objectRef, arrayList2, arrayList);
        Object value = objectRef.getValue();
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt.m150888y(objArr, null, iM16161L2, 32);
        if (arrayList.isEmpty()) {
            objArrM16157F = this.root;
            Intrinsics.m151741g(objArrM16157F);
        } else {
            objArrM16157F = m16157F(this.root, i3, this.rootShift, arrayList.iterator());
        }
        int size = i3 + (arrayList.size() << 5);
        this.root = m16167T(objArrM16157F, size);
        this.tail = objArr;
        this.size = size + iM16161L2;
        return true;
    }

    /* JADX INFO: renamed from: O */
    private final int m16164O(Function1 predicate, int tailSize, ObjectRef bufferRef) {
        int iM16162M = m16162M(predicate, this.tail, tailSize, bufferRef);
        if (iM16162M == tailSize) {
            CommonFunctionsKt.m16441a(bufferRef.getValue() == this.tail);
            return tailSize;
        }
        Object value = bufferRef.getValue();
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt.m150888y(objArr, null, iM16162M, tailSize);
        this.tail = objArr;
        this.size = size() - (tailSize - iM16162M);
        return iM16162M;
    }

    /* JADX INFO: renamed from: R */
    private final Object[] m16165R(Object[] root, int shift, int index, ObjectRef tailCarry) {
        int iM16202a = UtilsKt.m16202a(index, shift);
        if (shift == 0) {
            Object obj = root[iM16202a];
            Object[] objArrO = ArraysKt.m150878o(root, m16181y(root), iM16202a, iM16202a + 1, 32);
            objArrO[31] = tailCarry.getValue();
            tailCarry.m16139b(obj);
            return objArrO;
        }
        int iM16202a2 = root[31] == null ? UtilsKt.m16202a(m16168U() - 1, shift) : 31;
        Object[] objArrM16181y = m16181y(root);
        int i3 = shift - 5;
        int i4 = iM16202a + 1;
        if (i4 <= iM16202a2) {
            while (true) {
                Object obj2 = objArrM16181y[iM16202a2];
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM16181y[iM16202a2] = m16165R((Object[]) obj2, i3, 0, tailCarry);
                if (iM16202a2 == i4) {
                    break;
                }
                iM16202a2--;
            }
        }
        Object obj3 = objArrM16181y[iM16202a];
        Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM16181y[iM16202a] = m16165R((Object[]) obj3, i3, index, tailCarry);
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: S */
    private final Object m16166S(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        CommonFunctionsKt.m16441a(index < size);
        if (size == 1) {
            Object obj = this.tail[0];
            m16156E(root, rootSize, shift);
            return obj;
        }
        Object[] objArr = this.tail;
        Object obj2 = objArr[index];
        Object[] objArrO = ArraysKt.m150878o(objArr, m16181y(objArr), index, index + 1, size);
        objArrO[size - 1] = null;
        this.root = root;
        this.tail = objArrO;
        this.size = (rootSize + size) - 1;
        this.rootShift = shift;
        return obj2;
    }

    /* JADX INFO: renamed from: T */
    private final Object[] m16167T(Object[] root, int size) {
        if (!((size & 31) == 0)) {
            PreconditionsKt.m15368a("invalid size");
        }
        if (size == 0) {
            this.rootShift = 0;
            return null;
        }
        int i3 = size - 1;
        while (true) {
            int i4 = this.rootShift;
            if ((i3 >> i4) != 0) {
                return m16154C(root, i3, i4);
            }
            this.rootShift = i4 - 5;
            Object[] objArr = root[0];
            Intrinsics.m151742h(objArr, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            root = objArr;
        }
    }

    /* JADX INFO: renamed from: U */
    private final int m16168U() {
        if (size() <= 32) {
            return 0;
        }
        return UtilsKt.m16205d(size());
    }

    /* JADX INFO: renamed from: V */
    private final Object[] m16169V(Object[] root, int shift, int index, Object e3, ObjectRef oldElementCarry) {
        int iM16202a = UtilsKt.m16202a(index, shift);
        Object[] objArrM16181y = m16181y(root);
        if (shift != 0) {
            Object obj = objArrM16181y[iM16202a];
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM16181y[iM16202a] = m16169V((Object[]) obj, shift - 5, index, e3, oldElementCarry);
            return objArrM16181y;
        }
        if (objArrM16181y != root) {
            ((AbstractList) this).modCount++;
        }
        oldElementCarry.m16139b(objArrM16181y[iM16202a]);
        objArrM16181y[iM16202a] = e3;
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: X */
    private final Object[] m16170X(int startLeafIndex, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorM16180x = m16180x(m16168U() >> 5);
        while (listIteratorM16180x.previousIndex() != startLeafIndex) {
            Object[] objArr = (Object[]) listIteratorM16180x.previous();
            ArraysKt.m150878o(objArr, nextBuffer, 0, 32 - rightShift, 32);
            nextBuffer = m16182z(objArr, rightShift);
            nullBuffers--;
            buffers[nullBuffers] = nextBuffer;
        }
        return (Object[]) listIteratorM16180x.previous();
    }

    /* JADX INFO: renamed from: Z */
    private final void m16171Z(Collection elements, int index, Object[] startBuffer, int startBufferSize, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArrM16152A;
        if (!(nullBuffers >= 1)) {
            PreconditionsKt.m15368a("requires at least one nullBuffer");
        }
        Object[] objArrM16181y = m16181y(startBuffer);
        buffers[0] = objArrM16181y;
        int i3 = index & 31;
        int size = ((index + elements.size()) - 1) & 31;
        int i4 = (startBufferSize - i3) + size;
        if (i4 < 32) {
            ArraysKt.m150878o(objArrM16181y, nextBuffer, size + 1, i3, startBufferSize);
        } else {
            int i5 = i4 - 31;
            if (nullBuffers == 1) {
                objArrM16152A = objArrM16181y;
            } else {
                objArrM16152A = m16152A();
                nullBuffers--;
                buffers[nullBuffers] = objArrM16152A;
            }
            int i6 = startBufferSize - i5;
            ArraysKt.m150878o(objArrM16181y, nextBuffer, 0, i6, startBufferSize);
            ArraysKt.m150878o(objArrM16181y, objArrM16152A, size + 1, i3, i6);
            nextBuffer = objArrM16152A;
        }
        Iterator<E> it = elements.iterator();
        m16175g(objArrM16181y, i3, it);
        for (int i7 = 1; i7 < nullBuffers; i7++) {
            buffers[i7] = m16175g(m16152A(), 0, it);
        }
        m16175g(nextBuffer, 0, it);
    }

    /* JADX INFO: renamed from: a0 */
    private final int m16172a0() {
        return m16173c0(size());
    }

    /* JADX INFO: renamed from: c0 */
    private final int m16173c0(int size) {
        return size <= 32 ? size : size - UtilsKt.m16205d(size);
    }

    /* JADX INFO: renamed from: f */
    private final Object[] m16174f(int index) {
        if (m16168U() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        Intrinsics.m151741g(objArr);
        for (int i3 = this.rootShift; i3 > 0; i3 -= 5) {
            Object[] objArr2 = objArr[UtilsKt.m16202a(index, i3)];
            Intrinsics.m151742h(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: g */
    private final Object[] m16175g(Object[] buffer, int bufferIndex, Iterator sourceIterator) {
        while (bufferIndex < 32 && sourceIterator.hasNext()) {
            buffer[bufferIndex] = sourceIterator.next();
            bufferIndex++;
        }
        return buffer;
    }

    /* JADX INFO: renamed from: o */
    private final void m16176o(Collection elements, int index, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        int i3 = index >> 5;
        Object[] objArrM16170X = m16170X(i3, rightShift, buffers, nullBuffers, nextBuffer);
        int iM16168U = nullBuffers - (((m16168U() >> 5) - 1) - i3);
        if (iM16168U < nullBuffers) {
            nextBuffer = buffers[iM16168U];
            Intrinsics.m151741g(nextBuffer);
        }
        m16171Z(elements, index, objArrM16170X, 32, buffers, iM16168U, nextBuffer);
    }

    /* JADX INFO: renamed from: p */
    private final Object[] m16177p(Object[] root, int shift, int index, Object element, ObjectRef elementCarry) {
        Object obj;
        int iM16202a = UtilsKt.m16202a(index, shift);
        if (shift == 0) {
            elementCarry.m16139b(root[31]);
            Object[] objArrO = ArraysKt.m150878o(root, m16181y(root), iM16202a + 1, iM16202a, 31);
            objArrO[iM16202a] = element;
            return objArrO;
        }
        Object[] objArrM16181y = m16181y(root);
        int i3 = shift - 5;
        Object obj2 = objArrM16181y[iM16202a];
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM16181y[iM16202a] = m16177p((Object[]) obj2, i3, index, element, elementCarry);
        while (true) {
            iM16202a++;
            if (iM16202a >= 32 || (obj = objArrM16181y[iM16202a]) == null) {
                break;
            }
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM16181y[iM16202a] = m16177p((Object[]) obj, i3, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrM16181y;
    }

    /* JADX INFO: renamed from: u */
    private final void m16178u(Object[] root, int index, Object element) {
        int iM16172a0 = m16172a0();
        Object[] objArrM16181y = m16181y(this.tail);
        if (iM16172a0 < 32) {
            ArraysKt.m150878o(this.tail, objArrM16181y, index + 1, index, iM16172a0);
            objArrM16181y[index] = element;
            this.root = root;
            this.tail = objArrM16181y;
            this.size = size() + 1;
            return;
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt.m150878o(objArr, objArrM16181y, index + 1, index, 31);
        objArrM16181y[index] = element;
        m16159H(root, objArrM16181y, m16153B(obj));
    }

    /* JADX INFO: renamed from: w */
    private final boolean m16179w(Object[] buffer) {
        return buffer.length == 33 && buffer[32] == this.ownership;
    }

    /* JADX INFO: renamed from: x */
    private final ListIterator m16180x(int index) {
        Object[] objArr = this.root;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM16168U = m16168U() >> 5;
        ListImplementation.m16446b(index, iM16168U);
        int i3 = this.rootShift;
        return i3 == 0 ? new SingleElementListIterator(objArr, index) : new TrieIterator(objArr, index, iM16168U, i3 / 5);
    }

    /* JADX INFO: renamed from: y */
    private final Object[] m16181y(Object[] buffer) {
        if (buffer == null) {
            return m16152A();
        }
        return m16179w(buffer) ? buffer : ArraysKt.m150882s(buffer, m16152A(), 0, 0, RangesKt.m151907h(buffer.length, 32), 6, null);
    }

    /* JADX INFO: renamed from: z */
    private final Object[] m16182z(Object[] buffer, int distance) {
        return m16179w(buffer) ? ArraysKt.m150878o(buffer, buffer, distance, 0, 32 - distance) : ArraysKt.m150878o(buffer, m16152A(), distance, 0, 32 - distance);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m16183P(Function1 predicate) {
        boolean zM16163N = m16163N(predicate);
        if (zM16163N) {
            ((AbstractList) this).modCount++;
        }
        return zM16163N;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        ListImplementation.m16446b(index, size());
        if (index == size()) {
            add(element);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM16168U = m16168U();
        if (index >= iM16168U) {
            m16178u(this.root, index - iM16168U, element);
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArr = this.root;
        Intrinsics.m151741g(objArr);
        m16178u(m16177p(objArr, this.rootShift, index, element, objectRef), 0, objectRef.getValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        ((AbstractList) this).modCount++;
        int iM16172a0 = m16172a0();
        if (iM16172a0 < 32) {
            Object[] objArrM16181y = m16181y(this.tail);
            objArrM16181y[iM16172a0] = element;
            this.tail = objArrM16181y;
            this.size = size() + 1;
        } else {
            m16159H(this.root, this.tail, m16153B(element));
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection elements) {
        Object[] objArrO;
        ListImplementation.m16446b(index, size());
        if (index == size()) {
            return addAll(elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i3 = (index >> 5) << 5;
        int size = (((size() - i3) + elements.size()) - 1) / 32;
        if (size == 0) {
            CommonFunctionsKt.m16441a(index >= m16168U());
            int i4 = index & 31;
            int size2 = ((index + elements.size()) - 1) & 31;
            Object[] objArr = this.tail;
            Object[] objArrO2 = ArraysKt.m150878o(objArr, m16181y(objArr), size2 + 1, i4, m16172a0());
            m16175g(objArrO2, i4, elements.iterator());
            this.tail = objArrO2;
            this.size = size() + elements.size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM16172a0 = m16172a0();
        int iM16173c0 = m16173c0(size() + elements.size());
        if (index >= m16168U()) {
            objArrO = m16152A();
            m16171Z(elements, index, this.tail, iM16172a0, objArr2, size, objArrO);
        } else if (iM16173c0 > iM16172a0) {
            int i5 = iM16173c0 - iM16172a0;
            objArrO = m16182z(this.tail, i5);
            m16176o(elements, index, i5, objArr2, size, objArrO);
        } else {
            int i6 = iM16172a0 - iM16173c0;
            objArrO = ArraysKt.m150878o(this.tail, m16152A(), 0, i6, iM16172a0);
            int i7 = 32 - i6;
            Object[] objArrM16182z = m16182z(this.tail, i7);
            int i8 = size - 1;
            objArr2[i8] = objArrM16182z;
            m16176o(elements, index, i7, objArr2, i8, objArrM16182z);
        }
        this.root = m16158G(this.root, i3, objArr2);
        this.tail = objArrO;
        this.size = size() + elements.size();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM16172a0 = m16172a0();
        Iterator<E> it = elements.iterator();
        if (32 - iM16172a0 >= elements.size()) {
            this.tail = m16175g(m16181y(this.tail), iM16172a0, it);
            this.size = size() + elements.size();
        } else {
            int size = ((elements.size() + iM16172a0) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = m16175g(m16181y(this.tail), iM16172a0, it);
            for (int i3 = 1; i3 < size; i3++) {
                objArr[i3] = m16175g(m16152A(), 0, it);
            }
            this.root = m16158G(this.root, m16168U(), objArr);
            this.tail = m16175g(m16152A(), 0, it);
            this.size = size() + elements.size();
        }
        return true;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder
    public PersistentList build() {
        PersistentList persistentVector;
        if (this.root == this.vectorRoot && this.tail == this.vectorTail) {
            persistentVector = this.vector;
        } else {
            this.ownership = new MutabilityOwnership();
            Object[] objArr = this.root;
            this.vectorRoot = objArr;
            Object[] objArr2 = this.tail;
            this.vectorTail = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.root;
                Intrinsics.m151741g(objArr3);
                persistentVector = new PersistentVector(objArr3, this.tail, size(), this.rootShift);
            } else if (objArr2.length == 0) {
                persistentVector = UtilsKt.m16203b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.tail, size());
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
                persistentVector = new SmallPersistentVector(objArrCopyOf);
            }
        }
        this.vector = persistentVector;
        return persistentVector;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: d */
    public Object mo16185d(int index) {
        ListImplementation.m16445a(index, size());
        ((AbstractList) this).modCount++;
        int iM16168U = m16168U();
        if (index >= iM16168U) {
            return m16166S(this.root, iM16168U, this.rootShift, index - iM16168U);
        }
        ObjectRef objectRef = new ObjectRef(this.tail[0]);
        Object[] objArr = this.root;
        Intrinsics.m151741g(objArr);
        m16166S(m16165R(objArr, this.rootShift, index, objectRef), iM16168U, this.rootShift, 0);
        return objectRef.getValue();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        ListImplementation.m16445a(index, size());
        return m16174f(index)[index & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    /* JADX INFO: renamed from: j */
    public final int m16186j() {
        return ((AbstractList) this).modCount;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Object[] getRoot() {
        return this.root;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        ListImplementation.m16446b(index, size());
        return new PersistentVectorMutableIterator(this, index);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getRootShift() {
        return this.rootShift;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Object[] getTail() {
        return this.tail;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(final Collection elements) {
        return m16183P(new Function1<E, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(elements.contains(obj));
            }
        });
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        ListImplementation.m16445a(index, size());
        if (m16168U() > index) {
            ObjectRef objectRef = new ObjectRef(null);
            Object[] objArr = this.root;
            Intrinsics.m151741g(objArr);
            this.root = m16169V(objArr, this.rootShift, index, element, objectRef);
            return objectRef.getValue();
        }
        Object[] objArrM16181y = m16181y(this.tail);
        if (objArrM16181y != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i3 = index & 31;
        Object obj = objArrM16181y[i3];
        objArrM16181y[i3] = element;
        this.tail = objArrM16181y;
        return obj;
    }
}
