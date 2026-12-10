package androidx.compose.runtime;

import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\bU\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u0000 ý\u00012\u00020\u0001:\u0002þ\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0019J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010*J\u001f\u00101\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105J'\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010&J!\u00107\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010*JG\u0010A\u001a\u00020\f2\u0006\u0010<\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2&\u0010@\u001a\"\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u0001`?H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010&J\u0017\u0010F\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010GJ\u001b\u0010K\u001a\u00020\t*\u00020J2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010GJ\u001b\u0010O\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010LJ\u001b\u0010P\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010LJ#\u0010Q\u001a\u00020\u000f*\u00020J2\u0006\u0010N\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010RJ\u001b\u0010S\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010LJ\u001b\u0010T\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010LJ/\u0010W\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b^\u0010GJ\u0015\u0010_\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b_\u0010\u0014J\u0015\u0010`\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b`\u0010GJ\u0015\u0010a\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\ba\u0010GJ\u0017\u0010b\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bb\u0010cJ\u0015\u0010d\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bd\u0010GJ\u0017\u0010e\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\be\u0010cJ\u0015\u0010f\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bf\u0010\u0014J\u0015\u0010g\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bg\u0010\u0014J\u001d\u0010h\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\bh\u00102J\u0017\u0010i\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bi\u0010cJ\u0017\u0010j\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020>¢\u0006\u0004\bj\u0010kJ\u0015\u0010l\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bl\u0010GJ\u0015\u0010n\u001a\u00020\u000f2\u0006\u0010m\u001a\u00020\f¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\u000f¢\u0006\u0004\bp\u0010\u0017J\u0019\u0010q\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bq\u0010\bJ\u001f\u0010r\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\t¢\u0006\u0004\bu\u0010\u0019J\u0017\u0010v\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u000f¢\u0006\u0004\bx\u0010\u0017J\u0017\u0010y\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\by\u0010wJ\u001f\u0010z\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bz\u0010sJ\u0017\u0010{\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b{\u0010wJ!\u0010|\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b|\u0010}J\u001d\u0010~\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b~\u0010]J*\u0010\u007f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\"\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020>2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J#\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0085\u0001\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0088\u0001\u0010GJ\u001a\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0089\u0001\u0010GJ\u001a\u0010\u008a\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u008a\u0001\u0010GJ\u0018\u0010\u008c\u0001\u001a\u00020\u000f2\u0007\u0010\u008b\u0001\u001a\u00020\t¢\u0006\u0005\b\u008c\u0001\u0010\u0019J\u000f\u0010\u008d\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008d\u0001\u0010\u0017J\u000f\u0010\u008e\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008e\u0001\u0010\u0017J\u000f\u0010\u008f\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008f\u0001\u0010\u0017J\u000f\u0010\u0090\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0090\u0001\u0010\u0017J\"\u0010\u0092\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0092\u0001\u00108J!\u0010\u0093\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0093\u0001\u00108J,\u0010\u0094\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\t¢\u0006\u0005\b\u0096\u0001\u0010!J\u0017\u0010\u0097\u0001\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0005\b\u0097\u0001\u0010\u0019J\u0018\u0010\u0098\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\t¢\u0006\u0005\b\u009a\u0001\u0010!J\u0010\u0010\u009b\u0001\u001a\u00020\f¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0018\u0010\u009e\u0001\u001a\u00020\u000f2\u0007\u0010\u009d\u0001\u001a\u00020\t¢\u0006\u0005\b\u009e\u0001\u0010\u0019J1\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0006\u0010Y\u001a\u00020>2\u0007\u0010\u009d\u0001\u001a\u00020\t2\u0007\u0010\u009f\u0001\u001a\u00020\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J2\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t2\t\b\u0002\u0010£\u0001\u001a\u00020\f¢\u0006\u0006\b¤\u0001\u0010¥\u0001J0\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0007\u0010\u009d\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010¨\u0001\u001a\u00020>2\b\b\u0002\u0010'\u001a\u00020\t¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010ª\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0005\bª\u0001\u0010\u0019J\u0018\u0010«\u0001\u001a\u00020\t2\u0006\u0010Y\u001a\u00020>¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001c\u0010°\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0006\b°\u0001\u0010©\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\"\u0010»\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R+\u0010À\u0001\u001a\u0014\u0012\u0004\u0012\u00020>0¼\u0001j\t\u0012\u0004\u0012\u00020>`½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R8\u0010@\u001a\"\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u0001`?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R#\u0010Ç\u0001\u001a\f\u0012\u0005\u0012\u00030Ä\u0001\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010É\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u008e\u0001R\u0019\u0010Ë\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008e\u0001R\u0019\u0010Í\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u008e\u0001R\u0019\u0010Ï\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u008e\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010\u008e\u0001R\u0019\u0010Ó\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010\u008e\u0001R\u0019\u0010Õ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010\u008e\u0001R\u0019\u0010×\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010\u008e\u0001R\u0019\u0010Ù\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010\u008e\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010ß\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ü\u0001R\u0018\u0010á\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010Ü\u0001R+\u0010ä\u0001\u001a\u0014\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010â\u0001\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Æ\u0001R)\u0010è\u0001\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bæ\u0001\u0010\u008e\u0001\u001a\u0005\bç\u0001\u0010!R)\u0010ë\u0001\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bé\u0001\u0010\u008e\u0001\u001a\u0005\bê\u0001\u0010!R(\u0010\"\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bì\u0001\u0010\u008e\u0001\u001a\u0005\bí\u0001\u0010!R*\u0010ð\u0001\u001a\u00020\f2\u0007\u0010å\u0001\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bï\u0001\u0010\u009c\u0001R\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0015\u0010V\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bô\u0001\u0010!R\u0013\u0010ö\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010!R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b÷\u0001\u0010\u009c\u0001R\u0014\u0010ù\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bø\u0001\u0010\u009c\u0001R\u0014\u0010û\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bú\u0001\u0010\u009c\u0001R\u0015\u0010,\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010!¨\u0006ÿ\u0001"}, m150671d2 = {"Landroidx/compose/runtime/SlotWriter;", "", "Landroidx/compose/runtime/SlotTable;", C13832nb.f102275Q, "<init>", "(Landroidx/compose/runtime/SlotTable;)V", "value", "L0", "(Ljava/lang/Object;)Ljava/lang/Object;", "", C14170v8.h.f104159W, "objectKey", "", "isNode", "aux", "", "l1", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "group", "N", "(I)Z", "M", "M0", "()V", "s1", "(I)V", "Landroidx/compose/runtime/PrioritySet;", "set", "t1", "(ILandroidx/compose/runtime/PrioritySet;)V", "J", "T0", "S0", "()I", "parent", "endGroup", "firstChild", "X", "(III)V", "index", "z0", "B0", "(II)V", "K", "size", "q0", "r0", "start", "len", "P0", "(II)Z", "Landroidx/compose/runtime/GroupSourceInformation;", "h1", "(I)Landroidx/compose/runtime/GroupSourceInformation;", "Q0", "x1", "(ILjava/lang/Object;)V", "previousGapStart", "newGapStart", "q1", "gapStart", "Ljava/util/HashMap;", "Landroidx/compose/runtime/Anchor;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "N0", "(IILjava/util/HashMap;)Z", "originalLocation", "newLocation", "w0", "j0", "(I)I", "dataIndex", "R", "", "I0", "([II)I", "P", "address", "Q", "c1", "u1", "([III)V", "G0", "H", "gapLen", "capacity", "S", "(IIII)I", "anchor", "O", "(III)I", "K0", "(II)I", "J0", "t0", "F0", "k0", "l0", "(I)Ljava/lang/Object;", "m0", "i0", "p0", "n0", "o0", "D0", "E0", "(Landroidx/compose/runtime/Anchor;)Ljava/lang/Object;", "H0", "normalClose", "L", "(Z)V", "R0", "p1", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/runtime/Anchor;Ljava/lang/Object;)V", "count", "n1", "r1", "(Ljava/lang/Object;)V", "y1", "w1", "v1", "W0", "V0", "(ILjava/lang/Object;)Ljava/lang/Object;", "d1", "U0", "(IILjava/lang/Object;)Ljava/lang/Object;", "X0", "()Ljava/lang/Object;", "b1", "(Landroidx/compose/runtime/Anchor;I)Ljava/lang/Object;", "groupIndex", "a1", "(II)Ljava/lang/Object;", "g1", "f1", "e1", "amount", "D", "Z0", "I", "U", "j1", "dataKey", "k1", "m1", "i1", "(ILjava/lang/Object;Ljava/lang/Object;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "W", "(Landroidx/compose/runtime/Anchor;)V", "Y0", "O0", "()Z", "offset", "y0", "writer", "", "C0", "(Landroidx/compose/runtime/Anchor;ILandroidx/compose/runtime/SlotWriter;)Ljava/util/List;", "removeSourceGroup", "x0", "(Landroidx/compose/runtime/SlotTable;IZ)Ljava/util/List;", "A0", "(ILandroidx/compose/runtime/SlotTable;I)Ljava/util/List;", "E", "(I)Landroidx/compose/runtime/Anchor;", "u0", "F", "(Landroidx/compose/runtime/Anchor;)I", "", "toString", "()Ljava/lang/String;", "o1", "a", "Landroidx/compose/runtime/SlotTable;", "h0", "()Landroidx/compose/runtime/SlotTable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "groups", "", "c", "[Ljava/lang/Object;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/ArrayList;", "anchors", "e", "Ljava/util/HashMap;", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntSet;", "f", "Landroidx/collection/MutableIntObjectMap;", "calledByMap", "g", "groupGapStart", "h", "groupGapLen", "i", "currentSlot", "j", "currentSlotEnd", CampaignEx.JSON_KEY_AD_K, "slotsGapStart", "l", "slotsGapLen", "m", "slotsGapOwner", C13832nb.f102296q, "insertCount", "o", "nodeCount", "Landroidx/compose/runtime/IntStack;", TtmlNode.TAG_P, "Landroidx/compose/runtime/IntStack;", "startStack", CampaignEx.JSON_KEY_AD_Q, "endStack", "r", "nodeCountStack", "Landroidx/collection/MutableObjectList;", "s", "deferredSlotWrites", "<set-?>", "t", "c0", "currentGroup", "u", "d0", "currentGroupEnd", "v", "e0", "w", "Z", "closed", "x", "Landroidx/compose/runtime/PrioritySet;", "pendingRecalculateMarks", "Y", "g0", "slotsSize", "s0", "b0", "collectingSourceInformation", "a0", "collectingCalledInformation", "f0", "y", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SlotWriter {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z */
    public static final int f25044z = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SlotTable table;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] groups;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] slots;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ArrayList anchors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private HashMap sourceInformationMap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private MutableIntObjectMap calledByMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int groupGapStart;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int groupGapLen;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int slotsGapStart;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int slotsGapLen;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int slotsGapOwner;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int insertCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int nodeCount;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private MutableIntObjectMap deferredSlotWrites;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int currentGroup;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int currentGroupEnd;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private PrioritySet pendingRecalculateMarks;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final IntStack startStack = new IntStack();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final IntStack endStack = new IntStack();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final IntStack nodeCountStack = new IntStack();

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int parent = -1;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/runtime/SlotWriter$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SlotWriter;", "fromWriter", "", "fromIndex", "toWriter", "", "updateFromCursor", "updateToCursor", "removeSourceGroup", "", "Landroidx/compose/runtime/Anchor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/SlotWriter;ILandroidx/compose/runtime/SlotWriter;ZZZ)Ljava/util/List;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final List m15792b(SlotWriter fromWriter, int fromIndex, SlotWriter toWriter, boolean updateFromCursor, boolean updateToCursor, boolean removeSourceGroup) {
            boolean zM15680P0;
            List listN;
            int iM15774m0 = fromWriter.m15774m0(fromIndex);
            int i3 = fromIndex + iM15774m0;
            int iM15679P = fromWriter.m15679P(fromIndex);
            int iM15679P2 = fromWriter.m15679P(i3);
            int i4 = iM15679P2 - iM15679P;
            boolean zM15674M = fromWriter.m15674M(fromIndex);
            toWriter.m15710q0(iM15774m0);
            toWriter.m15713r0(i4, toWriter.getCurrentGroup());
            if (fromWriter.groupGapStart < i3) {
                fromWriter.m15728z0(i3);
            }
            if (fromWriter.slotsGapStart < iM15679P2) {
                fromWriter.m15664B0(iM15679P2, i3);
            }
            int[] iArr = toWriter.groups;
            int currentGroup = toWriter.getCurrentGroup();
            ArraysKt.m150876m(fromWriter.groups, iArr, currentGroup * 5, fromIndex * 5, i3 * 5);
            Object[] objArr = toWriter.slots;
            int i5 = toWriter.currentSlot;
            ArraysKt.m150878o(fromWriter.slots, objArr, i5, iM15679P, iM15679P2);
            int parent = toWriter.getParent();
            SlotTableKt.m15637b0(iArr, currentGroup, parent);
            int i6 = currentGroup - fromIndex;
            int i7 = currentGroup + iM15774m0;
            int iM15681Q = i5 - toWriter.m15681Q(iArr, currentGroup);
            int i8 = toWriter.slotsGapOwner;
            int i9 = toWriter.slotsGapLen;
            int length = objArr.length;
            int i10 = i8;
            int i11 = currentGroup;
            while (true) {
                zM15680P0 = false;
                if (i11 >= i7) {
                    break;
                }
                if (i11 != currentGroup) {
                    SlotTableKt.m15637b0(iArr, i11, SlotTableKt.m15627T(iArr, i11) + i6);
                }
                SlotTableKt.m15631X(iArr, i11, toWriter.m15684S(toWriter.m15681Q(iArr, i11) + iM15681Q, i10 < i11 ? 0 : toWriter.slotsGapStart, i9, length));
                if (i11 == i10) {
                    i10++;
                }
                i11++;
                iM15681Q = iM15681Q;
                i7 = i7;
            }
            int i12 = i7;
            toWriter.slotsGapOwner = i10;
            int iM15623P = SlotTableKt.m15623P(fromWriter.anchors, fromIndex, fromWriter.m15763f0());
            int iM15623P2 = SlotTableKt.m15623P(fromWriter.anchors, i3, fromWriter.m15763f0());
            if (iM15623P < iM15623P2) {
                ArrayList arrayList = fromWriter.anchors;
                ArrayList arrayList2 = new ArrayList(iM15623P2 - iM15623P);
                for (int i13 = iM15623P; i13 < iM15623P2; i13++) {
                    Anchor anchor = (Anchor) arrayList.get(i13);
                    anchor.m14857c(anchor.getLocation() + i6);
                    arrayList2.add(anchor);
                }
                toWriter.anchors.addAll(SlotTableKt.m15623P(toWriter.anchors, toWriter.getCurrentGroup(), toWriter.m15763f0()), arrayList2);
                arrayList.subList(iM15623P, iM15623P2).clear();
                listN = arrayList2;
            } else {
                listN = CollectionsKt.m151042n();
            }
            if (!listN.isEmpty()) {
                HashMap map = fromWriter.sourceInformationMap;
                HashMap map2 = toWriter.sourceInformationMap;
                if (map != null && map2 != null) {
                    int size = listN.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        Anchor anchor2 = (Anchor) listN.get(i14);
                        GroupSourceInformation groupSourceInformation = (GroupSourceInformation) map.get(anchor2);
                        if (groupSourceInformation != null) {
                            map.remove(anchor2);
                            map2.put(anchor2, groupSourceInformation);
                        }
                    }
                }
            }
            int parent2 = toWriter.getParent();
            GroupSourceInformation groupSourceInformationM15698h1 = toWriter.m15698h1(parent);
            if (groupSourceInformationM15698h1 != null) {
                int iM15616I = parent2 + 1;
                int currentGroup2 = toWriter.getCurrentGroup();
                int i15 = -1;
                while (iM15616I < currentGroup2) {
                    i15 = iM15616I;
                    iM15616I = SlotTableKt.m15616I(toWriter.groups, iM15616I) + iM15616I;
                }
                groupSourceInformationM15698h1.m15250b(toWriter, i15, currentGroup2);
            }
            int iM15738H0 = fromWriter.m15738H0(fromIndex);
            if (removeSourceGroup) {
                if (updateFromCursor) {
                    zM15680P0 = iM15738H0 >= 0;
                    if (zM15680P0) {
                        fromWriter.m15770j1();
                        fromWriter.m15731D(iM15738H0 - fromWriter.getCurrentGroup());
                        fromWriter.m15770j1();
                    }
                    fromWriter.m15731D(fromIndex - fromWriter.getCurrentGroup());
                    boolean zM15741O0 = fromWriter.m15741O0();
                    if (zM15680P0) {
                        fromWriter.m15753Z0();
                        fromWriter.m15743T();
                        fromWriter.m15753Z0();
                        fromWriter.m15743T();
                    }
                    zM15680P0 = zM15741O0;
                } else {
                    zM15680P0 = fromWriter.m15680P0(fromIndex, iM15774m0);
                    fromWriter.m15682Q0(iM15679P, i4, fromIndex - 1);
                }
            }
            if (zM15680P0) {
                ComposerKt.m15097s("Unexpectedly removed anchors");
            }
            toWriter.nodeCount += SlotTableKt.m15621N(iArr, currentGroup) ? 1 : SlotTableKt.m15624Q(iArr, currentGroup);
            if (updateToCursor) {
                toWriter.currentGroup = i12;
                toWriter.currentSlot = i5 + i4;
            }
            if (zM15674M) {
                toWriter.m15715s1(parent);
            }
            return listN;
        }

        /* JADX INFO: renamed from: c */
        static /* synthetic */ List m15793c(Companion companion, SlotWriter slotWriter, int i3, SlotWriter slotWriter2, boolean z2, boolean z3, boolean z4, int i4, Object obj) {
            return companion.m15792b(slotWriter, i3, slotWriter2, z2, z3, (i4 & 32) != 0 ? true : z4);
        }
    }

    public SlotWriter(SlotTable slotTable) {
        this.table = slotTable;
        this.groups = slotTable.getGroups();
        this.slots = slotTable.getSlots();
        this.anchors = slotTable.getAnchors();
        this.sourceInformationMap = slotTable.getSourceInformationMap();
        this.calledByMap = slotTable.getCalledByMap();
        this.groupGapStart = slotTable.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - slotTable.getGroupsSize();
        this.slotsGapStart = slotTable.getSlotsSize();
        this.slotsGapLen = this.slots.length - slotTable.getSlotsSize();
        this.slotsGapOwner = slotTable.getGroupsSize();
        this.currentGroupEnd = slotTable.getGroupsSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public final void m15664B0(int index, int group) {
        int i3 = this.slotsGapLen;
        int i4 = this.slotsGapStart;
        int i5 = this.slotsGapOwner;
        if (i4 != index) {
            Object[] objArr = this.slots;
            if (index < i4) {
                ArraysKt.m150878o(objArr, objArr, index + i3, index, i4);
            } else {
                ArraysKt.m150878o(objArr, objArr, i4, i4 + i3, index + i3);
            }
        }
        int iMin = Math.min(group + 1, m15763f0());
        if (i5 != iMin) {
            int length = this.slots.length - i3;
            if (iMin < i5) {
                int iM15701j0 = m15701j0(iMin);
                int iM15701j1 = m15701j0(i5);
                int i6 = this.groupGapStart;
                while (iM15701j0 < iM15701j1) {
                    int iM15613F = SlotTableKt.m15613F(this.groups, iM15701j0);
                    if (!(iM15613F >= 0)) {
                        ComposerKt.m15097s("Unexpected anchor value, expected a positive anchor");
                    }
                    SlotTableKt.m15631X(this.groups, iM15701j0, -((length - iM15613F) + 1));
                    iM15701j0++;
                    if (iM15701j0 == i6) {
                        iM15701j0 += this.groupGapLen;
                    }
                }
            } else {
                int iM15701j2 = m15701j0(i5);
                int iM15701j3 = m15701j0(iMin);
                while (iM15701j2 < iM15701j3) {
                    int iM15613F2 = SlotTableKt.m15613F(this.groups, iM15701j2);
                    if (!(iM15613F2 < 0)) {
                        ComposerKt.m15097s("Unexpected anchor value, expected a negative anchor");
                    }
                    SlotTableKt.m15631X(this.groups, iM15701j2, iM15613F2 + length + 1);
                    iM15701j2++;
                    if (iM15701j2 == this.groupGapStart) {
                        iM15701j2 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = index;
    }

    /* JADX INFO: renamed from: G0 */
    private final int m15666G0(int[] iArr, int i3) {
        return m15681Q(iArr, i3);
    }

    /* JADX INFO: renamed from: H */
    private final int m15667H(int[] iArr, int i3) {
        return m15681Q(iArr, i3) + SlotTableKt.m15612E(SlotTableKt.m15615H(iArr, i3) >> 29);
    }

    /* JADX INFO: renamed from: I0 */
    private final int m15668I0(int[] iArr, int i3) {
        return m15670J0(SlotTableKt.m15627T(iArr, m15701j0(i3)));
    }

    /* JADX INFO: renamed from: J */
    private final boolean m15669J(int group) {
        int iM15774m0 = group + 1;
        int iM15774m1 = group + m15774m0(group);
        while (iM15774m0 < iM15774m1) {
            if (SlotTableKt.m15610C(this.groups, m15701j0(iM15774m0))) {
                return true;
            }
            iM15774m0 += m15774m0(iM15774m0);
        }
        return false;
    }

    /* JADX INFO: renamed from: J0 */
    private final int m15670J0(int index) {
        return index > -2 ? index : m15763f0() + index + 2;
    }

    /* JADX INFO: renamed from: K */
    private final void m15671K() {
        int i3 = this.slotsGapStart;
        ArraysKt.m150888y(this.slots, null, i3, this.slotsGapLen + i3);
    }

    /* JADX INFO: renamed from: K0 */
    private final int m15672K0(int index, int gapStart) {
        return index < gapStart ? index : -((m15763f0() - index) + 2);
    }

    /* JADX INFO: renamed from: L0 */
    private final Object m15673L0(Object value) {
        Object objM15750X0 = m15750X0();
        m15749W0(value);
        return objM15750X0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final boolean m15674M(int group) {
        return group >= 0 && SlotTableKt.m15610C(this.groups, m15701j0(group));
    }

    /* JADX INFO: renamed from: M0 */
    private final void m15675M0() {
        PrioritySet prioritySet = this.pendingRecalculateMarks;
        if (prioritySet != null) {
            while (prioritySet.m15373b()) {
                m15717t1(prioritySet.m15375d(), prioritySet);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private final boolean m15676N(int group) {
        return group >= 0 && SlotTableKt.m15611D(this.groups, m15701j0(group));
    }

    /* JADX INFO: renamed from: N0 */
    private final boolean m15677N0(int gapStart, int size, HashMap sourceInformationMap) {
        int i3 = size + gapStart;
        int iM15623P = SlotTableKt.m15623P(this.anchors, i3, m15688Y() - this.groupGapLen);
        if (iM15623P >= this.anchors.size()) {
            iM15623P--;
        }
        int i4 = iM15623P + 1;
        int i5 = 0;
        while (iM15623P >= 0) {
            Anchor anchor = (Anchor) this.anchors.get(iM15623P);
            int iM15735F = m15735F(anchor);
            if (iM15735F < gapStart) {
                break;
            }
            if (iM15735F < i3) {
                anchor.m14857c(Integer.MIN_VALUE);
                if (sourceInformationMap != null) {
                }
                if (i5 == 0) {
                    i5 = iM15623P + 1;
                }
                i4 = iM15623P;
            }
            iM15623P--;
        }
        boolean z2 = i4 < i5;
        if (z2) {
            this.anchors.subList(i4, i5).clear();
        }
        return z2;
    }

    /* JADX INFO: renamed from: O */
    private final int m15678O(int anchor, int gapLen, int capacity) {
        return anchor < 0 ? (capacity - gapLen) + anchor + 1 : anchor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final int m15679P(int index) {
        return m15681Q(this.groups, m15701j0(index));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public final boolean m15680P0(int start, int len) {
        boolean zM15677N0 = false;
        if (len > 0) {
            ArrayList arrayList = this.anchors;
            m15728z0(start);
            zM15677N0 = arrayList.isEmpty() ? false : m15677N0(start, len, this.sourceInformationMap);
            this.groupGapStart = start;
            this.groupGapLen += len;
            int i3 = this.slotsGapOwner;
            if (i3 > start) {
                this.slotsGapOwner = Math.max(start, i3 - len);
            }
            int i4 = this.currentGroupEnd;
            if (i4 >= this.groupGapStart) {
                this.currentGroupEnd = i4 - len;
            }
            int i5 = this.parent;
            if (m15676N(i5)) {
                m15715s1(i5);
            }
        }
        return zM15677N0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final int m15681Q(int[] iArr, int i3) {
        return i3 >= m15688Y() ? this.slots.length - this.slotsGapLen : m15678O(SlotTableKt.m15613F(iArr, i3), this.slotsGapLen, this.slots.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final void m15682Q0(int start, int len, int group) {
        if (len > 0) {
            int i3 = this.slotsGapLen;
            int i4 = start + len;
            m15664B0(i4, group);
            this.slotsGapStart = start;
            this.slotsGapLen = i3 + len;
            ArraysKt.m150888y(this.slots, null, start, i4);
            int i5 = this.currentSlotEnd;
            if (i5 >= start) {
                this.currentSlotEnd = i5 - len;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final int m15683R(int dataIndex) {
        return dataIndex < this.slotsGapStart ? dataIndex : dataIndex + this.slotsGapLen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final int m15684S(int index, int gapStart, int gapLen, int capacity) {
        return index > gapStart ? -(((capacity - gapLen) - index) + 1) : index;
    }

    /* JADX INFO: renamed from: S0 */
    private final int m15685S0() {
        int iM15688Y = (m15688Y() - this.groupGapLen) - this.endStack.m15264i();
        this.currentGroupEnd = iM15688Y;
        return iM15688Y;
    }

    /* JADX INFO: renamed from: T0 */
    private final void m15686T0() {
        this.endStack.m15265j((m15688Y() - this.groupGapLen) - this.currentGroupEnd);
    }

    /* JADX INFO: renamed from: X */
    private final void m15687X(int parent, int endGroup, int firstChild) {
        int iM15672K0 = m15672K0(parent, this.groupGapStart);
        while (firstChild < endGroup) {
            SlotTableKt.m15637b0(this.groups, m15701j0(firstChild), iM15672K0);
            int iM15616I = SlotTableKt.m15616I(this.groups, m15701j0(firstChild)) + firstChild;
            m15687X(firstChild, iM15616I, firstChild + 1);
            firstChild = iM15616I;
        }
    }

    /* JADX INFO: renamed from: Y */
    private final int m15688Y() {
        return this.groups.length / 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public final int m15692c1(int[] iArr, int i3) {
        return i3 >= m15688Y() ? this.slots.length - this.slotsGapLen : m15678O(SlotTableKt.m15629V(iArr, i3), this.slotsGapLen, this.slots.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public final GroupSourceInformation m15698h1(int group) {
        Anchor anchorM15779o1;
        HashMap map = this.sourceInformationMap;
        if (map == null || (anchorM15779o1 = m15779o1(group)) == null) {
            return null;
        }
        return (GroupSourceInformation) map.get(anchorM15779o1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final int m15701j0(int index) {
        return index < this.groupGapStart ? index : index + this.groupGapLen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l1 */
    private final void m15704l1(int key, Object objectKey, boolean isNode, Object aux) {
        int iM15616I;
        GroupSourceInformation groupSourceInformationM15698h1;
        int i3 = this.parent;
        boolean z2 = this.insertCount > 0;
        this.nodeCountStack.m15265j(this.nodeCount);
        if (z2) {
            int i4 = this.currentGroup;
            int iM15681Q = m15681Q(this.groups, m15701j0(i4));
            m15710q0(1);
            this.currentSlot = iM15681Q;
            this.currentSlotEnd = iM15681Q;
            int iM15701j0 = m15701j0(i4);
            Composer.Companion companion = Composer.INSTANCE;
            int i5 = objectKey != companion.m14946a() ? 1 : 0;
            int i6 = (isNode || aux == companion.m14946a()) ? 0 : 1;
            int iM15684S = m15684S(iM15681Q, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (iM15684S >= 0 && this.slotsGapOwner < i4) {
                iM15684S = -(((this.slots.length - this.slotsGapLen) - iM15684S) + 1);
            }
            SlotTableKt.m15620M(this.groups, iM15701j0, key, isNode, i5, i6, this.parent, iM15684S);
            int i7 = (isNode ? 1 : 0) + i5 + i6;
            if (i7 > 0) {
                m15713r0(i7, i4);
                Object[] objArr = this.slots;
                int i8 = this.currentSlot;
                if (isNode) {
                    objArr[i8] = aux;
                    i8++;
                }
                if (i5 != 0) {
                    objArr[i8] = objectKey;
                    i8++;
                }
                if (i6 != 0) {
                    objArr[i8] = aux;
                    i8++;
                }
                this.currentSlot = i8;
            }
            this.nodeCount = 0;
            iM15616I = i4 + 1;
            this.parent = i4;
            this.currentGroup = iM15616I;
            if (i3 >= 0 && (groupSourceInformationM15698h1 = m15698h1(i3)) != null) {
                groupSourceInformationM15698h1.m15255i(this, i4);
            }
        } else {
            this.startStack.m15265j(i3);
            m15686T0();
            int i9 = this.currentGroup;
            int iM15701j1 = m15701j0(i9);
            if (!Intrinsics.m151739e(aux, Composer.INSTANCE.m14946a())) {
                if (isNode) {
                    m15787w1(aux);
                } else {
                    m15782r1(aux);
                }
            }
            this.currentSlot = m15692c1(this.groups, iM15701j1);
            this.currentSlotEnd = m15681Q(this.groups, m15701j0(this.currentGroup + 1));
            this.nodeCount = SlotTableKt.m15624Q(this.groups, iM15701j1);
            this.parent = i9;
            this.currentGroup = i9 + 1;
            iM15616I = i9 + SlotTableKt.m15616I(this.groups, iM15701j1);
        }
        this.currentGroupEnd = iM15616I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final void m15710q0(int size) {
        if (size > 0) {
            int i3 = this.currentGroup;
            m15728z0(i3);
            int i4 = this.groupGapStart;
            int i5 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i6 = length - i5;
            if (i5 < size) {
                int iMax = Math.max(Math.max(length * 2, i6 + size), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i6;
                ArraysKt.m150876m(iArr, iArr2, 0, 0, i4 * 5);
                ArraysKt.m150876m(iArr, iArr2, (i4 + i7) * 5, (i5 + i4) * 5, length * 5);
                this.groups = iArr2;
                i5 = i7;
            }
            int i8 = this.currentGroupEnd;
            if (i8 >= i4) {
                this.currentGroupEnd = i8 + size;
            }
            int i9 = i4 + size;
            this.groupGapStart = i9;
            this.groupGapLen = i5 - size;
            int iM15684S = m15684S(i6 > 0 ? m15679P(i3 + size) : 0, this.slotsGapOwner >= i4 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i10 = i4; i10 < i9; i10++) {
                SlotTableKt.m15631X(this.groups, i10, iM15684S);
            }
            int i11 = this.slotsGapOwner;
            if (i11 >= i4) {
                this.slotsGapOwner = i11 + size;
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    private final void m15711q1(int previousGapStart, int newGapStart) {
        Anchor anchor;
        int iM14855a;
        Anchor anchor2;
        int iM14855a2;
        int i3;
        int iM15688Y = m15688Y() - this.groupGapLen;
        if (previousGapStart >= newGapStart) {
            for (int iM15623P = SlotTableKt.m15623P(this.anchors, newGapStart, iM15688Y); iM15623P < this.anchors.size() && (iM14855a = (anchor = (Anchor) this.anchors.get(iM15623P)).getLocation()) >= 0; iM15623P++) {
                anchor.m14857c(-(iM15688Y - iM14855a));
            }
            return;
        }
        for (int iM15623P2 = SlotTableKt.m15623P(this.anchors, previousGapStart, iM15688Y); iM15623P2 < this.anchors.size() && (iM14855a2 = (anchor2 = (Anchor) this.anchors.get(iM15623P2)).getLocation()) < 0 && (i3 = iM14855a2 + iM15688Y) < newGapStart; iM15623P2++) {
            anchor2.m14857c(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final void m15713r0(int size, int group) {
        if (size > 0) {
            m15664B0(this.currentSlot, group);
            int i3 = this.slotsGapStart;
            int i4 = this.slotsGapLen;
            if (i4 < size) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + size), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                ArraysKt.m150878o(objArr, objArr2, 0, 0, i3);
                ArraysKt.m150878o(objArr, objArr2, i3 + i7, i4 + i3, length);
                this.slots = objArr2;
                i4 = i7;
            }
            int i8 = this.currentSlotEnd;
            if (i8 >= i3) {
                this.currentSlotEnd = i8 + size;
            }
            this.slotsGapStart = i3 + size;
            this.slotsGapLen = i4 - size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s1 */
    public final void m15715s1(int group) {
        if (group >= 0) {
            PrioritySet prioritySet = this.pendingRecalculateMarks;
            if (prioritySet == null) {
                prioritySet = new PrioritySet(null, 1, 0 == true ? 1 : 0);
                this.pendingRecalculateMarks = prioritySet;
            }
            prioritySet.m15372a(group);
        }
    }

    /* JADX INFO: renamed from: t1 */
    private final void m15717t1(int group, PrioritySet set) {
        int iM15701j0 = m15701j0(group);
        boolean zM15669J = m15669J(group);
        if (SlotTableKt.m15611D(this.groups, iM15701j0) != zM15669J) {
            SlotTableKt.m15630W(this.groups, iM15701j0, zM15669J);
            int iM15738H0 = m15738H0(group);
            if (iM15738H0 >= 0) {
                set.m15372a(iM15738H0);
            }
        }
    }

    /* JADX INFO: renamed from: u1 */
    private final void m15719u1(int[] iArr, int i3, int i4) {
        SlotTableKt.m15631X(iArr, i3, m15684S(i4, this.slotsGapStart, this.slotsGapLen, this.slots.length));
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ void m15721v0(SlotWriter slotWriter, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = slotWriter.parent;
        }
        slotWriter.m15785u0(i3);
    }

    /* JADX INFO: renamed from: w0 */
    private final void m15723w0(int originalLocation, int newLocation, int size) {
        Anchor anchor;
        int iM15735F;
        int i3 = size + originalLocation;
        int iM15763f0 = m15763f0();
        int iM15623P = SlotTableKt.m15623P(this.anchors, originalLocation, iM15763f0);
        ArrayList arrayList = new ArrayList();
        if (iM15623P >= 0) {
            while (iM15623P < this.anchors.size() && (iM15735F = m15735F((anchor = (Anchor) this.anchors.get(iM15623P)))) >= originalLocation && iM15735F < i3) {
                arrayList.add(anchor);
                this.anchors.remove(iM15623P);
            }
        }
        int i4 = newLocation - originalLocation;
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            Anchor anchor2 = (Anchor) arrayList.get(i5);
            int iM15735F2 = m15735F(anchor2) + i4;
            if (iM15735F2 >= this.groupGapStart) {
                anchor2.m14857c(-(iM15763f0 - iM15735F2));
            } else {
                anchor2.m14857c(iM15735F2);
            }
            this.anchors.add(SlotTableKt.m15623P(this.anchors, iM15735F2, iM15763f0), anchor2);
        }
    }

    /* JADX INFO: renamed from: x1 */
    private final void m15725x1(int index, Object value) {
        int iM15701j0 = m15701j0(index);
        int[] iArr = this.groups;
        if (!(iM15701j0 < iArr.length && SlotTableKt.m15621N(iArr, iM15701j0))) {
            ComposerKt.m15097s("Updating the node of a group at " + index + " that was not created with as a node group");
        }
        this.slots[m15683R(m15666G0(this.groups, iM15701j0))] = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m15728z0(int index) {
        int i3 = this.groupGapLen;
        int i4 = this.groupGapStart;
        if (i4 != index) {
            if (!this.anchors.isEmpty()) {
                m15711q1(i4, index);
            }
            if (i3 > 0) {
                int[] iArr = this.groups;
                int i5 = index * 5;
                int i6 = i3 * 5;
                int i7 = i4 * 5;
                if (index < i4) {
                    ArraysKt.m150876m(iArr, iArr, i6 + i5, i5, i7);
                } else {
                    ArraysKt.m150876m(iArr, iArr, i7, i7 + i6, i5 + i6);
                }
            }
            if (index < i4) {
                i4 = index + i3;
            }
            int iM15688Y = m15688Y();
            ComposerKt.m15076Q(i4 < iM15688Y);
            while (i4 < iM15688Y) {
                int iM15627T = SlotTableKt.m15627T(this.groups, i4);
                int iM15672K0 = m15672K0(m15670J0(iM15627T), index);
                if (iM15672K0 != iM15627T) {
                    SlotTableKt.m15637b0(this.groups, i4, iM15672K0);
                }
                i4++;
                if (i4 == index) {
                    i4 += i3;
                }
            }
        }
        this.groupGapStart = index;
    }

    /* JADX INFO: renamed from: A0 */
    public final List m15729A0(int offset, SlotTable table, int index) {
        ComposerKt.m15076Q(this.insertCount <= 0 && m15774m0(this.currentGroup + offset) == 1);
        int i3 = this.currentGroup;
        int i4 = this.currentSlot;
        int i5 = this.currentSlotEnd;
        m15731D(offset);
        m15770j1();
        m15739I();
        SlotWriter slotWriterM15584A = table.m15584A();
        try {
            List listM15793c = Companion.m15793c(INSTANCE, slotWriterM15584A, index, this, false, true, false, 32, null);
            slotWriterM15584A.m15740L(true);
            m15744U();
            m15743T();
            this.currentGroup = i3;
            this.currentSlot = i4;
            this.currentSlotEnd = i5;
            return listM15793c;
        } catch (Throwable th) {
            slotWriterM15584A.m15740L(false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final List m15730C0(Anchor anchor, int offset, SlotWriter writer) {
        ComposerKt.m15076Q(writer.insertCount > 0);
        ComposerKt.m15076Q(this.insertCount == 0);
        ComposerKt.m15076Q(anchor.m14856b());
        int iM15735F = m15735F(anchor) + offset;
        int i3 = this.currentGroup;
        ComposerKt.m15076Q(i3 <= iM15735F && iM15735F < this.currentGroupEnd);
        int iM15738H0 = m15738H0(iM15735F);
        int iM15774m0 = m15774m0(iM15735F);
        int iM15736F0 = m15784t0(iM15735F) ? 1 : m15736F0(iM15735F);
        List listM15793c = Companion.m15793c(INSTANCE, this, iM15735F, writer, false, false, false, 32, null);
        m15715s1(iM15738H0);
        boolean z2 = iM15736F0 > 0;
        while (iM15738H0 >= i3) {
            int iM15701j0 = m15701j0(iM15738H0);
            int[] iArr = this.groups;
            SlotTableKt.m15632Y(iArr, iM15701j0, SlotTableKt.m15616I(iArr, iM15701j0) - iM15774m0);
            if (z2) {
                if (SlotTableKt.m15621N(this.groups, iM15701j0)) {
                    z2 = false;
                } else {
                    int[] iArr2 = this.groups;
                    SlotTableKt.m15635a0(iArr2, iM15701j0, SlotTableKt.m15624Q(iArr2, iM15701j0) - iM15736F0);
                }
            }
            iM15738H0 = m15738H0(iM15738H0);
        }
        if (z2) {
            ComposerKt.m15076Q(this.nodeCount >= iM15736F0);
            this.nodeCount -= iM15736F0;
        }
        return listM15793c;
    }

    /* JADX INFO: renamed from: D */
    public final void m15731D(int amount) {
        boolean z2 = false;
        if (!(amount >= 0)) {
            ComposerKt.m15097s("Cannot seek backwards");
        }
        if (!(this.insertCount <= 0)) {
            PreconditionsKt.m15369b("Cannot call seek() while inserting");
        }
        if (amount == 0) {
            return;
        }
        int i3 = this.currentGroup + amount;
        if (i3 >= this.parent && i3 <= this.currentGroupEnd) {
            z2 = true;
        }
        if (!z2) {
            ComposerKt.m15097s("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
        }
        this.currentGroup = i3;
        int iM15681Q = m15681Q(this.groups, m15701j0(i3));
        this.currentSlot = iM15681Q;
        this.currentSlotEnd = iM15681Q;
    }

    /* JADX INFO: renamed from: D0 */
    public final Object m15732D0(int index) {
        int iM15701j0 = m15701j0(index);
        if (SlotTableKt.m15621N(this.groups, iM15701j0)) {
            return this.slots[m15683R(m15666G0(this.groups, iM15701j0))];
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final Anchor m15733E(int index) {
        ArrayList arrayList = this.anchors;
        int iM15628U = SlotTableKt.m15628U(arrayList, index, m15763f0());
        if (iM15628U >= 0) {
            return (Anchor) arrayList.get(iM15628U);
        }
        if (index > this.groupGapStart) {
            index = -(m15763f0() - index);
        }
        Anchor anchor = new Anchor(index);
        arrayList.add(-(iM15628U + 1), anchor);
        return anchor;
    }

    /* JADX INFO: renamed from: E0 */
    public final Object m15734E0(Anchor anchor) {
        return m15732D0(anchor.m14859e(this));
    }

    /* JADX INFO: renamed from: F */
    public final int m15735F(Anchor anchor) {
        int iM14855a = anchor.getLocation();
        return iM14855a < 0 ? iM14855a + m15763f0() : iM14855a;
    }

    /* JADX INFO: renamed from: F0 */
    public final int m15736F0(int index) {
        return SlotTableKt.m15624Q(this.groups, m15701j0(index));
    }

    /* JADX INFO: renamed from: G */
    public final void m15737G(Anchor anchor, Object value) {
        if (!(this.insertCount == 0)) {
            ComposerKt.m15097s("Can only append a slot if not current inserting");
        }
        int i3 = this.currentSlot;
        int i4 = this.currentSlotEnd;
        int iM15735F = m15735F(anchor);
        int iM15681Q = m15681Q(this.groups, m15701j0(iM15735F + 1));
        this.currentSlot = iM15681Q;
        this.currentSlotEnd = iM15681Q;
        m15713r0(1, iM15735F);
        if (i3 >= iM15681Q) {
            i3++;
            i4++;
        }
        this.slots[iM15681Q] = value;
        this.currentSlot = i3;
        this.currentSlotEnd = i4;
    }

    /* JADX INFO: renamed from: H0 */
    public final int m15738H0(int index) {
        return m15668I0(this.groups, index);
    }

    /* JADX INFO: renamed from: I */
    public final void m15739I() {
        int i3 = this.insertCount;
        this.insertCount = i3 + 1;
        if (i3 == 0) {
            m15686T0();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m15740L(boolean normalClose) {
        this.closed = true;
        if (normalClose && this.startStack.m15259d()) {
            m15728z0(m15763f0());
            m15664B0(this.slots.length - this.slotsGapLen, this.groupGapStart);
            m15671K();
            m15675M0();
        }
        this.table.m15592f(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m15741O0() {
        Anchor anchorM15779o1;
        if (!(this.insertCount == 0)) {
            ComposerKt.m15097s("Cannot remove group while inserting");
        }
        int i3 = this.currentGroup;
        int i4 = this.currentSlot;
        int iM15681Q = m15681Q(this.groups, m15701j0(i3));
        int iM15751Y0 = m15751Y0();
        GroupSourceInformation groupSourceInformationM15698h1 = m15698h1(this.parent);
        if (groupSourceInformationM15698h1 != null && (anchorM15779o1 = m15779o1(i3)) != null) {
            groupSourceInformationM15698h1.m15253g(anchorM15779o1);
        }
        PrioritySet prioritySet = this.pendingRecalculateMarks;
        if (prioritySet != null) {
            while (prioritySet.m15373b() && prioritySet.m15374c() >= i3) {
                prioritySet.m15375d();
            }
        }
        boolean zM15680P0 = m15680P0(i3, this.currentGroup - i3);
        m15682Q0(iM15681Q, this.currentSlot - iM15681Q, i3 - 1);
        this.currentGroup = i3;
        this.currentSlot = i4;
        this.nodeCount -= iM15751Y0;
        return zM15680P0;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m15742R0() {
        if (!(this.insertCount == 0)) {
            ComposerKt.m15097s("Cannot reset when inserting");
        }
        m15675M0();
        this.currentGroup = 0;
        this.currentGroupEnd = m15688Y() - this.groupGapLen;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
        this.nodeCount = 0;
    }

    /* JADX INFO: renamed from: T */
    public final int m15743T() {
        MutableObjectList mutableObjectList;
        boolean z2 = this.insertCount > 0;
        int i3 = this.currentGroup;
        int i4 = this.currentGroupEnd;
        int i5 = this.parent;
        int iM15701j0 = m15701j0(i5);
        int i6 = this.nodeCount;
        int i7 = i3 - i5;
        boolean zM15621N = SlotTableKt.m15621N(this.groups, iM15701j0);
        if (z2) {
            MutableIntObjectMap mutableIntObjectMap = this.deferredSlotWrites;
            if (mutableIntObjectMap != null && (mutableObjectList = (MutableObjectList) mutableIntObjectMap.m2279c(i5)) != null) {
                Object[] objArr = mutableObjectList.content;
                int i8 = mutableObjectList._size;
                for (int i9 = 0; i9 < i8; i9++) {
                    m15673L0(objArr[i9]);
                }
            }
            SlotTableKt.m15632Y(this.groups, iM15701j0, i7);
            SlotTableKt.m15635a0(this.groups, iM15701j0, i6);
            this.nodeCount = this.nodeCountStack.m15264i() + (zM15621N ? 1 : i6);
            int iM15668I0 = m15668I0(this.groups, i5);
            this.parent = iM15668I0;
            int iM15763f0 = iM15668I0 < 0 ? m15763f0() : m15701j0(iM15668I0 + 1);
            int iM15681Q = iM15763f0 >= 0 ? m15681Q(this.groups, iM15763f0) : 0;
            this.currentSlot = iM15681Q;
            this.currentSlotEnd = iM15681Q;
        } else {
            if (!(i3 == i4)) {
                ComposerKt.m15097s("Expected to be at the end of a group");
            }
            int iM15616I = SlotTableKt.m15616I(this.groups, iM15701j0);
            int iM15624Q = SlotTableKt.m15624Q(this.groups, iM15701j0);
            SlotTableKt.m15632Y(this.groups, iM15701j0, i7);
            SlotTableKt.m15635a0(this.groups, iM15701j0, i6);
            int iM15264i = this.startStack.m15264i();
            m15685S0();
            this.parent = iM15264i;
            int iM15668I1 = m15668I0(this.groups, i5);
            int iM15264i2 = this.nodeCountStack.m15264i();
            this.nodeCount = iM15264i2;
            if (iM15668I1 == iM15264i) {
                this.nodeCount = iM15264i2 + (zM15621N ? 0 : i6 - iM15624Q);
            } else {
                int i10 = i7 - iM15616I;
                int i11 = zM15621N ? 0 : i6 - iM15624Q;
                if (i10 != 0 || i11 != 0) {
                    while (iM15668I1 != 0 && iM15668I1 != iM15264i && (i11 != 0 || i10 != 0)) {
                        int iM15701j1 = m15701j0(iM15668I1);
                        if (i10 != 0) {
                            SlotTableKt.m15632Y(this.groups, iM15701j1, SlotTableKt.m15616I(this.groups, iM15701j1) + i10);
                        }
                        if (i11 != 0) {
                            int[] iArr = this.groups;
                            SlotTableKt.m15635a0(iArr, iM15701j1, SlotTableKt.m15624Q(iArr, iM15701j1) + i11);
                        }
                        if (SlotTableKt.m15621N(this.groups, iM15701j1)) {
                            i11 = 0;
                        }
                        iM15668I1 = m15668I0(this.groups, iM15668I1);
                    }
                }
                this.nodeCount += i11;
            }
        }
        return i6;
    }

    /* JADX INFO: renamed from: U */
    public final void m15744U() {
        if (!(this.insertCount > 0)) {
            PreconditionsKt.m15369b("Unbalanced begin/end insert");
        }
        int i3 = this.insertCount - 1;
        this.insertCount = i3;
        if (i3 == 0) {
            if (!(this.nodeCountStack.getTos() == this.startStack.getTos())) {
                ComposerKt.m15097s("startGroup/endGroup mismatch while inserting");
            }
            m15685S0();
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final Object m15745U0(int group, int index, Object value) {
        int iM15683R = m15683R(m15760d1(group, index));
        Object[] objArr = this.slots;
        Object obj = objArr[iM15683R];
        objArr[iM15683R] = value;
        return obj;
    }

    /* JADX INFO: renamed from: V */
    public final void m15746V(int index) {
        boolean z2 = false;
        if (!(this.insertCount <= 0)) {
            ComposerKt.m15097s("Cannot call ensureStarted() while inserting");
        }
        int i3 = this.parent;
        if (i3 != index) {
            if (index >= i3 && index < this.currentGroupEnd) {
                z2 = true;
            }
            if (!z2) {
                ComposerKt.m15097s("Started group at " + index + " must be a subgroup of the group at " + i3);
            }
            int i4 = this.currentGroup;
            int i5 = this.currentSlot;
            int i6 = this.currentSlotEnd;
            this.currentGroup = index;
            m15770j1();
            this.currentGroup = i4;
            this.currentSlot = i5;
            this.currentSlotEnd = i6;
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final Object m15747V0(int index, Object value) {
        return m15745U0(this.currentGroup, index, value);
    }

    /* JADX INFO: renamed from: W */
    public final void m15748W(Anchor anchor) {
        m15746V(anchor.m14859e(this));
    }

    /* JADX INFO: renamed from: W0 */
    public final void m15749W0(Object value) {
        if (!(this.currentSlot <= this.currentSlotEnd)) {
            ComposerKt.m15097s("Writing to an invalid slot");
        }
        this.slots[m15683R(this.currentSlot - 1)] = value;
    }

    /* JADX INFO: renamed from: X0 */
    public final Object m15750X0() {
        if (this.insertCount > 0) {
            m15713r0(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i3 = this.currentSlot;
        this.currentSlot = i3 + 1;
        return objArr[m15683R(i3)];
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m15751Y0() {
        int iM15701j0 = m15701j0(this.currentGroup);
        int iM15616I = this.currentGroup + SlotTableKt.m15616I(this.groups, iM15701j0);
        this.currentGroup = iM15616I;
        this.currentSlot = m15681Q(this.groups, m15701j0(iM15616I));
        if (SlotTableKt.m15621N(this.groups, iM15701j0)) {
            return 1;
        }
        return SlotTableKt.m15624Q(this.groups, iM15701j0);
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m15753Z0() {
        int i3 = this.currentGroupEnd;
        this.currentGroup = i3;
        this.currentSlot = m15681Q(this.groups, m15701j0(i3));
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m15754a0() {
        return this.calledByMap != null;
    }

    /* JADX INFO: renamed from: a1 */
    public final Object m15755a1(int groupIndex, int index) {
        int iM15692c1 = m15692c1(this.groups, m15701j0(groupIndex));
        int iM15681Q = m15681Q(this.groups, m15701j0(groupIndex + 1));
        int i3 = index + iM15692c1;
        if (iM15692c1 > i3 || i3 >= iM15681Q) {
            return Composer.INSTANCE.m14946a();
        }
        return this.slots[m15683R(i3)];
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m15756b0() {
        return this.sourceInformationMap != null;
    }

    /* JADX INFO: renamed from: b1 */
    public final Object m15757b1(Anchor anchor, int index) {
        return m15755a1(m15735F(anchor), index);
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    /* JADX INFO: renamed from: d1 */
    public final int m15760d1(int group, int index) {
        int iM15692c1 = m15692c1(this.groups, m15701j0(group));
        int i3 = iM15692c1 + index;
        if (!(i3 >= iM15692c1 && i3 < m15681Q(this.groups, m15701j0(group + 1)))) {
            ComposerKt.m15097s("Write to an invalid slot index " + index + " for group " + group);
        }
        return i3;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: e1 */
    public final int m15762e1(int groupIndex) {
        return m15681Q(this.groups, m15701j0(groupIndex + m15774m0(groupIndex)));
    }

    /* JADX INFO: renamed from: f0 */
    public final int m15763f0() {
        return m15688Y() - this.groupGapLen;
    }

    /* JADX INFO: renamed from: f1 */
    public final int m15764f1(int groupIndex) {
        return m15681Q(this.groups, m15701j0(groupIndex + 1));
    }

    /* JADX INFO: renamed from: g0 */
    public final int m15765g0() {
        return this.slots.length - this.slotsGapLen;
    }

    /* JADX INFO: renamed from: g1 */
    public final int m15766g1(int groupIndex) {
        return m15692c1(this.groups, m15701j0(groupIndex));
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final SlotTable getTable() {
        return this.table;
    }

    /* JADX INFO: renamed from: i0 */
    public final Object m15768i0(int index) {
        int iM15701j0 = m15701j0(index);
        return SlotTableKt.m15617J(this.groups, iM15701j0) ? this.slots[m15667H(this.groups, iM15701j0)] : Composer.INSTANCE.m14946a();
    }

    /* JADX INFO: renamed from: i1 */
    public final void m15769i1(int key, Object objectKey, Object aux) {
        m15704l1(key, objectKey, false, aux);
    }

    /* JADX INFO: renamed from: j1 */
    public final void m15770j1() {
        if (!(this.insertCount == 0)) {
            ComposerKt.m15097s("Key must be supplied when inserting");
        }
        Composer.Companion companion = Composer.INSTANCE;
        m15704l1(0, companion.m14946a(), false, companion.m14946a());
    }

    /* JADX INFO: renamed from: k0 */
    public final int m15771k0(int index) {
        return SlotTableKt.m15622O(this.groups, m15701j0(index));
    }

    /* JADX INFO: renamed from: k1 */
    public final void m15772k1(int key, Object dataKey) {
        m15704l1(key, dataKey, false, Composer.INSTANCE.m14946a());
    }

    /* JADX INFO: renamed from: l0 */
    public final Object m15773l0(int index) {
        int iM15701j0 = m15701j0(index);
        if (SlotTableKt.m15619L(this.groups, iM15701j0)) {
            return this.slots[SlotTableKt.m15626S(this.groups, iM15701j0)];
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m15774m0(int index) {
        return SlotTableKt.m15616I(this.groups, m15701j0(index));
    }

    /* JADX INFO: renamed from: m1 */
    public final void m15775m1(int key, Object objectKey) {
        m15704l1(key, objectKey, true, Composer.INSTANCE.m14946a());
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m15776n0(int index) {
        return m15778o0(index, this.currentGroup);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m15777n1(int count) {
        ComposerKt.m15076Q(count > 0);
        int i3 = this.parent;
        int iM15692c1 = m15692c1(this.groups, m15701j0(i3));
        int iM15681Q = m15681Q(this.groups, m15701j0(i3 + 1)) - count;
        ComposerKt.m15076Q(iM15681Q >= iM15692c1);
        m15682Q0(iM15681Q, count, i3);
        int i4 = this.currentSlot;
        if (i4 >= iM15692c1) {
            this.currentSlot = i4 - count;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m15778o0(int index, int group) {
        int iM15258c;
        int iM15688Y;
        if (group == this.parent) {
            iM15688Y = this.currentGroupEnd;
        } else if (group <= this.startStack.m15263h(0) && (iM15258c = this.startStack.m15258c(group)) >= 0) {
            iM15688Y = (m15688Y() - this.groupGapLen) - this.endStack.m15261f(iM15258c);
        } else {
            int iM15774m0 = m15774m0(group);
            iM15688Y = iM15774m0 + group;
        }
        return index > group && index < iM15688Y;
    }

    /* JADX INFO: renamed from: o1 */
    public final Anchor m15779o1(int group) {
        if (group < 0 || group >= m15763f0()) {
            return null;
        }
        return SlotTableKt.m15614G(this.anchors, group, m15763f0());
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m15780p0(int index) {
        int i3 = this.parent;
        return (index > i3 && index < this.currentGroupEnd) || (i3 == 0 && index == 0);
    }

    /* JADX INFO: renamed from: p1 */
    public final Object m15781p1(Object value) {
        if (this.insertCount <= 0 || this.currentSlot == this.slotsGapStart) {
            return m15673L0(value);
        }
        MutableIntObjectMap mutableIntObjectMap = this.deferredSlotWrites;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i3 = 1;
        int i4 = 0;
        if (mutableIntObjectMap == null) {
            mutableIntObjectMap = new MutableIntObjectMap(i4, i3, defaultConstructorMarker);
        }
        this.deferredSlotWrites = mutableIntObjectMap;
        int i5 = this.parent;
        Object objM2279c = mutableIntObjectMap.m2279c(i5);
        if (objM2279c == null) {
            objM2279c = new MutableObjectList(i4, i3, defaultConstructorMarker);
            mutableIntObjectMap.m2401t(i5, objM2279c);
        }
        ((MutableObjectList) objM2279c).m2479l(value);
        return Composer.INSTANCE.m14946a();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m15782r1(Object value) {
        int iM15701j0 = m15701j0(this.currentGroup);
        if (!SlotTableKt.m15617J(this.groups, iM15701j0)) {
            ComposerKt.m15097s("Updating the data of a group that was not created with a data slot");
        }
        this.slots[m15683R(m15667H(this.groups, iM15701j0))] = value;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m15783s0() {
        int i3 = this.currentGroup;
        return i3 < this.currentGroupEnd && SlotTableKt.m15621N(this.groups, m15701j0(i3));
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m15784t0(int index) {
        return SlotTableKt.m15621N(this.groups, m15701j0(index));
    }

    public String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + m15763f0() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    /* JADX INFO: renamed from: u0 */
    public final void m15785u0(int group) {
        int iM15701j0 = m15701j0(group);
        if (SlotTableKt.m15618K(this.groups, iM15701j0)) {
            return;
        }
        SlotTableKt.m15633Z(this.groups, iM15701j0, true);
        if (SlotTableKt.m15611D(this.groups, iM15701j0)) {
            return;
        }
        m15715s1(m15738H0(group));
    }

    /* JADX INFO: renamed from: v1 */
    public final void m15786v1(Anchor anchor, Object value) {
        m15725x1(anchor.m14859e(this), value);
    }

    /* JADX INFO: renamed from: w1 */
    public final void m15787w1(Object value) {
        m15725x1(this.currentGroup, value);
    }

    /* JADX INFO: renamed from: x0 */
    public final List m15788x0(SlotTable table, int index, boolean removeSourceGroup) {
        boolean z2 = false;
        z2 = true;
        ComposerKt.m15076Q(this.insertCount > 0);
        if (index != 0 || this.currentGroup != 0 || this.table.getGroupsSize() != 0 || SlotTableKt.m15616I(table.getGroups(), index) != table.getGroupsSize()) {
            SlotWriter slotWriterM15584A = table.m15584A();
            try {
                return INSTANCE.m15792b(slotWriterM15584A, index, this, true, true, removeSourceGroup);
            } finally {
                slotWriterM15584A.m15740L(z2);
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList arrayList = this.anchors;
        HashMap map = this.sourceInformationMap;
        MutableIntObjectMap mutableIntObjectMap = this.calledByMap;
        int[] groups = table.getGroups();
        int groupsSize = table.getGroupsSize();
        Object[] slots = table.getSlots();
        int slotsSize = table.getSlotsSize();
        HashMap sourceInformationMap = table.getSourceInformationMap();
        MutableIntObjectMap calledByMap = table.getCalledByMap();
        this.groups = groups;
        this.slots = slots;
        this.anchors = table.getAnchors();
        this.groupGapStart = groupsSize;
        this.groupGapLen = (groups.length / 5) - groupsSize;
        this.slotsGapStart = slotsSize;
        this.slotsGapLen = slots.length - slotsSize;
        this.slotsGapOwner = groupsSize;
        this.sourceInformationMap = sourceInformationMap;
        this.calledByMap = calledByMap;
        table.m15586C(iArr, 0, objArr, 0, arrayList, map, mutableIntObjectMap);
        return this.anchors;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m15789y0(int offset) {
        if (!(this.insertCount == 0)) {
            ComposerKt.m15097s("Cannot move a group while inserting");
        }
        if (!(offset >= 0)) {
            ComposerKt.m15097s("Parameter offset is out of bounds");
        }
        if (offset == 0) {
            return;
        }
        int i3 = this.currentGroup;
        int i4 = this.parent;
        int i5 = this.currentGroupEnd;
        int iM15616I = i3;
        for (int i6 = offset; i6 > 0; i6--) {
            iM15616I += SlotTableKt.m15616I(this.groups, m15701j0(iM15616I));
            if (!(iM15616I <= i5)) {
                ComposerKt.m15097s("Parameter offset is out of bounds");
            }
        }
        int iM15616I2 = SlotTableKt.m15616I(this.groups, m15701j0(iM15616I));
        int iM15681Q = m15681Q(this.groups, m15701j0(this.currentGroup));
        int iM15681Q2 = m15681Q(this.groups, m15701j0(iM15616I));
        int i7 = iM15616I + iM15616I2;
        int iM15681Q3 = m15681Q(this.groups, m15701j0(i7));
        int i8 = iM15681Q3 - iM15681Q2;
        m15713r0(i8, Math.max(this.currentGroup - 1, 0));
        m15710q0(iM15616I2);
        int[] iArr = this.groups;
        int iM15701j0 = m15701j0(i7) * 5;
        ArraysKt.m150876m(iArr, iArr, m15701j0(i3) * 5, iM15701j0, (iM15616I2 * 5) + iM15701j0);
        if (i8 > 0) {
            Object[] objArr = this.slots;
            ArraysKt.m150878o(objArr, objArr, iM15681Q, m15683R(iM15681Q2 + i8), m15683R(iM15681Q3 + i8));
        }
        int i9 = iM15681Q2 + i8;
        int i10 = i9 - iM15681Q;
        int i11 = this.slotsGapStart;
        int i12 = this.slotsGapLen;
        int length = this.slots.length;
        int i13 = this.slotsGapOwner;
        int i14 = i3 + iM15616I2;
        int i15 = i3;
        while (i15 < i14) {
            int iM15701j1 = m15701j0(i15);
            int i16 = i11;
            int i17 = i10;
            m15719u1(iArr, iM15701j1, m15684S(m15681Q(iArr, iM15701j1) - i10, i13 < iM15701j1 ? 0 : i16, i12, length));
            i15++;
            i11 = i16;
            i10 = i17;
        }
        m15723w0(i7, i3, iM15616I2);
        if (m15680P0(i7, iM15616I2)) {
            ComposerKt.m15097s("Unexpectedly removed anchors");
        }
        m15687X(i4, this.currentGroupEnd, i3);
        if (i8 > 0) {
            m15682Q0(i9, i8, i7 - 1);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final void m15790y1() {
        this.sourceInformationMap = this.table.getSourceInformationMap();
        this.calledByMap = this.table.getCalledByMap();
    }
}
