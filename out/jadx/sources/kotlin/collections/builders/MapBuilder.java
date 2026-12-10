package kotlin.collections.builders;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000b\b\u0000\u0018\u0000 <*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\f\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0013J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010*\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b*\u0010\"J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00028\u0001H\u0002¢\u0006\u0004\b,\u0010\"J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u0013J\u0017\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u0013J\u001f\u00103\u001a\u00020\u00192\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u000301H\u0002¢\u0006\u0004\b3\u00104J#\u00107\u001a\u00020\u00192\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000105H\u0002¢\u0006\u0004\b7\u00108J)\u0010\u0001\u001a\u00020\u00192\u0018\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010509H\u0002¢\u0006\u0004\b\u0001\u0010;J\u0019\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000101¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0019H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00192\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00192\u0006\u0010+\u001a\u00028\u0001H\u0016¢\u0006\u0004\bB\u0010AJ\u001a\u0010C\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bC\u0010DJ!\u0010E\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u00002\u0006\u0010+\u001a\u00028\u0001H\u0016¢\u0006\u0004\bE\u0010FJ%\u0010G\u001a\u00020\u00142\u0014\u0010:\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000101H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\bI\u0010DJ\u000f\u0010J\u001a\u00020\u0014H\u0016¢\u0006\u0004\bJ\u0010\u0011J\u001a\u0010L\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010KH\u0096\u0002¢\u0006\u0004\bL\u0010AJ\u000f\u0010M\u001a\u00020\fH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0014H\u0000¢\u0006\u0004\bR\u0010\u0011J\u0017\u0010S\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0000¢\u0006\u0004\bS\u0010\"J\u0017\u0010T\u001a\u00020\u00192\u0006\u0010 \u001a\u00028\u0000H\u0000¢\u0006\u0004\bT\u0010AJ#\u0010U\u001a\u00020\u00192\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000105H\u0000¢\u0006\u0004\bU\u00108J\u001b\u0010V\u001a\u00020\u00192\n\u0010S\u001a\u0006\u0012\u0002\b\u000309H\u0000¢\u0006\u0004\bV\u0010;J#\u0010W\u001a\u00020\u00192\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000105H\u0000¢\u0006\u0004\bW\u00108J\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010X\u001a\u00028\u0001H\u0000¢\u0006\u0004\bY\u0010AJ\u001b\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010ZH\u0000¢\u0006\u0004\b[\u0010\\J\u001b\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010]H\u0000¢\u0006\u0004\b\u0002\u0010^J\u001b\u0010`\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010_H\u0000¢\u0006\u0004\b`\u0010aR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010!R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010!R\u0016\u0010j\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010!R\u0016\u0010l\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010!R$\u0010p\u001a\u00020\f2\u0006\u0010m\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bn\u0010!\u001a\u0004\bo\u0010NR\u001e\u0010t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001e\u0010w\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010vR$\u0010z\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010yR$\u0010}\u001a\u00020\u00192\u0006\u0010m\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001e\u0010{\u001a\u0004\b|\u0010?R\u0014\u0010\u007f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010NR\u001e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R+\u0010\u008a\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0088\u00010\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0082\u0001R\u0016\u0010\u008c\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010N¨\u0006\u0093\u0001"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "", "N", C13832nb.f102296q, "y", "extraCapacity", "", "U", "(I)Z", "minCapacity", "x", "o", "()[Ljava/lang/Object;", C14170v8.h.f104159W, "I", "(Ljava/lang/Object;)I", "updateHashArray", "r", "(Z)V", "newHashSize", "O", "i", "M", "A", "value", "B", "index", "Q", "removedHash", "R", "", "other", "w", "(Ljava/util/Map;)Z", "", "entry", "L", "(Ljava/util/Map$Entry;)Z", "", "from", "(Ljava/util/Collection;)Z", TtmlNode.TAG_P, "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, "m", "S", "u", "t", "P", "element", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/collections/builders/MapBuilder$KeysItr;", "J", "()Lkotlin/collections/builders/MapBuilder$KeysItr;", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "()Lkotlin/collections/builders/MapBuilder$ValuesItr;", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "z", "()Lkotlin/collections/builders/MapBuilder$EntriesItr;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Object;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "[I", "f", "g", "h", "hashShift", "j", "modCount", "<set-?>", CampaignEx.JSON_KEY_AD_K, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "size", "Lkotlin/collections/builders/MapBuilderKeys;", "l", "Lkotlin/collections/builders/MapBuilderKeys;", "keysView", "Lkotlin/collections/builders/MapBuilderValues;", "Lkotlin/collections/builders/MapBuilderValues;", "valuesView", "Lkotlin/collections/builders/MapBuilderEntries;", "Lkotlin/collections/builders/MapBuilderEntries;", "entriesView", "Z", "isReadOnly$kotlin_stdlib", "isReadOnly", "E", "hashSize", "", "F", "()Ljava/util/Set;", "keys", "", "H", "()Ljava/util/Collection;", "values", "", "D", "entries", "C", "capacity", "Companion", "EntriesItr", "EntryRef", "Itr", "KeysItr", "ValuesItr", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q */
    private static final MapBuilder f175616q;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object[] keysArray;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] valuesArray;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int[] presenceArray;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int[] hashArray;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int maxProbeDistance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int length;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int hashShift;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int modCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private MapBuilderKeys keysView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private MapBuilderValues valuesView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private MapBuilderEntries entriesView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean isReadOnly;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "", "capacity", "c", "(I)I", "hashSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/collections/builders/MapBuilder;", "", "Empty", "Lkotlin/collections/builders/MapBuilder;", "e", "()Lkotlin/collections/builders/MapBuilder;", "INITIAL_CAPACITY", "I", "INITIAL_MAX_PROBE_DISTANCE", "MAGIC", "TOMBSTONE", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final int m151348c(int capacity) {
            return Integer.highestOneBit(RangesKt.m151903d(capacity, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final int m151349d(int hashSize) {
            return Integer.numberOfLeadingZeros(hashSize) + 1;
        }

        /* JADX INFO: renamed from: e */
        public final MapBuilder m151350e() {
            return MapBuilder.f175616q;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "j", "()Lkotlin/collections/builders/MapBuilder$EntryRef;", "", "l", "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/StringBuilder;)V", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntriesItr(MapBuilder map) {
            super(map);
            Intrinsics.m151744j(map, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public EntryRef next() {
            m151354a();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m151359h(index + 1);
            m151360i(index);
            EntryRef entryRef = new EntryRef(getMap(), getLastIndex());
            m151358g();
            return entryRef;
        }

        /* JADX INFO: renamed from: k */
        public final void m151352k(StringBuilder sb) {
            Intrinsics.m151744j(sb, "sb");
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m151359h(index + 1);
            m151360i(index);
            Object obj = getMap().keysArray[getLastIndex()];
            if (obj == getMap()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append(C13832nb.f102278T);
            Object[] objArr = getMap().valuesArray;
            Intrinsics.m151741g(objArr);
            Object obj2 = objArr[getLastIndex()];
            if (obj2 == getMap()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            m151358g();
        }

        /* JADX INFO: renamed from: l */
        public final int m151353l() {
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m151359h(index + 1);
            m151360i(index);
            Object obj = getMap().keysArray[getLastIndex()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = getMap().valuesArray;
            Intrinsics.m151741g(objArr);
            Object obj2 = objArr[getLastIndex()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m151358g();
            return iHashCode2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00028\u00032\u0006\u0010\n\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006 "}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "", "index", "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/collections/builders/MapBuilder;", "c", "I", "getKey", "()Ljava/lang/Object;", C14170v8.h.f104159W, "getValue", "value", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final MapBuilder map;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int index;

        public EntryRef(MapBuilder map, int i3) {
            Intrinsics.m151744j(map, "map");
            this.map = map;
            this.index = i3;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object other) {
            if (other instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) other;
                if (Intrinsics.m151739e(entry.getKey(), getKey()) && Intrinsics.m151739e(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object[] objArr = this.map.valuesArray;
            Intrinsics.m151741g(objArr);
            return objArr[this.index];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object newValue) {
            this.map.m151342q();
            Object[] objArrM151325o = this.map.m151325o();
            int i3 = this.index;
            Object obj = objArrM151325o[i3];
            objArrM151325o[i3] = newValue;
            return obj;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append(C13832nb.f102278T);
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\nR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u001f"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "", "g", "()V", "", "hasNext", "()Z", "remove", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/collections/builders/MapBuilder;", "f", "()Lkotlin/collections/builders/MapBuilder;", "", "c", "I", "()I", "h", "(I)V", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "lastIndex", "expectedModCount", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static class Itr<K, V> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final MapBuilder map;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int lastIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int expectedModCount;

        public Itr(MapBuilder map) {
            Intrinsics.m151744j(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = map.modCount;
            m151358g();
        }

        /* JADX INFO: renamed from: a */
        public final void m151354a() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getLastIndex() {
            return this.lastIndex;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final MapBuilder getMap() {
            return this.map;
        }

        /* JADX INFO: renamed from: g */
        public final void m151358g() {
            while (this.index < this.map.length) {
                int[] iArr = this.map.presenceArray;
                int i3 = this.index;
                if (iArr[i3] >= 0) {
                    return;
                } else {
                    this.index = i3 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m151359h(int i3) {
            this.index = i3;
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        /* JADX INFO: renamed from: i */
        public final void m151360i(int i3) {
            this.lastIndex = i3;
        }

        public final void remove() {
            m151354a();
            if (this.lastIndex == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.map.m151342q();
            this.map.m151314Q(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = this.map.modCount;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(MapBuilder map) {
            super(map);
            Intrinsics.m151744j(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m151354a();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m151359h(index + 1);
            m151360i(index);
            Object obj = getMap().keysArray[getLastIndex()];
            m151358g();
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m150671d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValuesItr(MapBuilder map) {
            super(map);
            Intrinsics.m151744j(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m151354a();
            if (getIndex() >= getMap().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m151359h(index + 1);
            m151360i(index);
            Object[] objArr = getMap().valuesArray;
            Intrinsics.m151741g(objArr);
            Object obj = objArr[getLastIndex()];
            m151358g();
            return obj;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        f175616q = mapBuilder;
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i3) {
        this(ListBuilderKt.m151298d(i3), null, new int[i3], new int[INSTANCE.m151348c(i3)], 2, 0);
    }

    private MapBuilder(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i3, int i4) {
        this.keysArray = objArr;
        this.valuesArray = objArr2;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i3;
        this.length = i4;
        this.hashShift = INSTANCE.m151349d(m151307E());
    }

    /* JADX INFO: renamed from: A */
    private final int m151305A(Object key) {
        int iM151308I = m151308I(key);
        int i3 = this.maxProbeDistance;
        while (true) {
            int i4 = this.hashArray[iM151308I];
            if (i4 == 0) {
                return -1;
            }
            if (i4 > 0) {
                int i5 = i4 - 1;
                if (Intrinsics.m151739e(this.keysArray[i5], key)) {
                    return i5;
                }
            }
            i3--;
            if (i3 < 0) {
                return -1;
            }
            iM151308I = iM151308I == 0 ? m151307E() - 1 : iM151308I - 1;
        }
    }

    /* JADX INFO: renamed from: B */
    private final int m151306B(Object value) {
        int i3 = this.length;
        while (true) {
            i3--;
            if (i3 < 0) {
                return -1;
            }
            if (this.presenceArray[i3] >= 0) {
                Object[] objArr = this.valuesArray;
                Intrinsics.m151741g(objArr);
                if (Intrinsics.m151739e(objArr[i3], value)) {
                    return i3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private final int m151307E() {
        return this.hashArray.length;
    }

    /* JADX INFO: renamed from: I */
    private final int m151308I(Object key) {
        return ((key != null ? key.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    /* JADX INFO: renamed from: K */
    private final boolean m151309K(Collection from) {
        boolean z2 = false;
        if (from.isEmpty()) {
            return false;
        }
        m151329y(from.size());
        Iterator it = from.iterator();
        while (it.hasNext()) {
            if (m151310L((Map.Entry) it.next())) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: L */
    private final boolean m151310L(Map.Entry entry) {
        int iM151340m = m151340m(entry.getKey());
        Object[] objArrM151325o = m151325o();
        if (iM151340m >= 0) {
            objArrM151325o[iM151340m] = entry.getValue();
            return true;
        }
        int i3 = (-iM151340m) - 1;
        if (Intrinsics.m151739e(entry.getValue(), objArrM151325o[i3])) {
            return false;
        }
        objArrM151325o[i3] = entry.getValue();
        return true;
    }

    /* JADX INFO: renamed from: M */
    private final boolean m151311M(int i3) {
        int iM151308I = m151308I(this.keysArray[i3]);
        int i4 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iM151308I] == 0) {
                iArr[iM151308I] = i3 + 1;
                this.presenceArray[i3] = iM151308I;
                return true;
            }
            i4--;
            if (i4 < 0) {
                return false;
            }
            iM151308I = iM151308I == 0 ? m151307E() - 1 : iM151308I - 1;
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m151312N() {
        this.modCount++;
    }

    /* JADX INFO: renamed from: O */
    private final void m151313O(int newHashSize) {
        m151312N();
        int i3 = 0;
        if (this.length > size()) {
            m151326r(false);
        }
        this.hashArray = new int[newHashSize];
        this.hashShift = INSTANCE.m151349d(newHashSize);
        while (i3 < this.length) {
            int i4 = i3 + 1;
            if (!m151311M(i3)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i3 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m151314Q(int index) {
        ListBuilderKt.m151300f(this.keysArray, index);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            ListBuilderKt.m151300f(objArr, index);
        }
        m151315R(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = size() - 1;
        m151312N();
    }

    /* JADX INFO: renamed from: R */
    private final void m151315R(int removedHash) {
        int iH = RangesKt.m151907h(this.maxProbeDistance * 2, m151307E() / 2);
        int i3 = 0;
        int i4 = removedHash;
        do {
            removedHash = removedHash == 0 ? m151307E() - 1 : removedHash - 1;
            i3++;
            if (i3 > this.maxProbeDistance) {
                this.hashArray[i4] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i5 = iArr[removedHash];
            if (i5 == 0) {
                iArr[i4] = 0;
                return;
            }
            if (i5 < 0) {
                iArr[i4] = -1;
            } else {
                int i6 = i5 - 1;
                if (((m151308I(this.keysArray[i6]) - removedHash) & (m151307E() - 1)) >= i3) {
                    this.hashArray[i4] = i5;
                    this.presenceArray[i6] = i4;
                }
                iH--;
            }
            i4 = removedHash;
            i3 = 0;
            iH--;
        } while (iH >= 0);
        this.hashArray[i4] = -1;
    }

    /* JADX INFO: renamed from: U */
    private final boolean m151316U(int extraCapacity) {
        int iM151330C = m151330C();
        int i3 = this.length;
        int i4 = iM151330C - i3;
        int size = i3 - size();
        return i4 < extraCapacity && i4 + size >= extraCapacity && size >= m151330C() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final Object[] m151325o() {
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrM151298d = ListBuilderKt.m151298d(m151330C());
        this.valuesArray = objArrM151298d;
        return objArrM151298d;
    }

    /* JADX INFO: renamed from: r */
    private final void m151326r(boolean updateHashArray) {
        int i3;
        Object[] objArr = this.valuesArray;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3 = this.length;
            if (i4 >= i3) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i6 = iArr[i4];
            if (i6 >= 0) {
                Object[] objArr2 = this.keysArray;
                objArr2[i5] = objArr2[i4];
                if (objArr != null) {
                    objArr[i5] = objArr[i4];
                }
                if (updateHashArray) {
                    iArr[i5] = i6;
                    this.hashArray[i6] = i5 + 1;
                }
                i5++;
            }
            i4++;
        }
        ListBuilderKt.m151301g(this.keysArray, i5, i3);
        if (objArr != null) {
            ListBuilderKt.m151301g(objArr, i5, this.length);
        }
        this.length = i5;
    }

    /* JADX INFO: renamed from: w */
    private final boolean m151327w(Map other) {
        return size() == other.size() && m151343t(other.entrySet());
    }

    /* JADX INFO: renamed from: x */
    private final void m151328x(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > m151330C()) {
            int iM150812e = AbstractList.INSTANCE.m150812e(m151330C(), minCapacity);
            this.keysArray = ListBuilderKt.m151299e(this.keysArray, iM150812e);
            Object[] objArr = this.valuesArray;
            this.valuesArray = objArr != null ? ListBuilderKt.m151299e(objArr, iM150812e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iM150812e);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iM151348c = INSTANCE.m151348c(iM150812e);
            if (iM151348c > m151307E()) {
                m151313O(iM151348c);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m151329y(int n2) {
        if (m151316U(n2)) {
            m151326r(true);
        } else {
            m151328x(this.length + n2);
        }
    }

    /* JADX INFO: renamed from: C */
    public final int m151330C() {
        return this.keysArray.length;
    }

    /* JADX INFO: renamed from: D */
    public Set m151331D() {
        MapBuilderEntries mapBuilderEntries = this.entriesView;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries mapBuilderEntries2 = new MapBuilderEntries(this);
        this.entriesView = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    /* JADX INFO: renamed from: F */
    public Set m151332F() {
        MapBuilderKeys mapBuilderKeys = this.keysView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys mapBuilderKeys2 = new MapBuilderKeys(this);
        this.keysView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: H */
    public Collection m151334H() {
        MapBuilderValues mapBuilderValues = this.valuesView;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues mapBuilderValues2 = new MapBuilderValues(this);
        this.valuesView = mapBuilderValues2;
        return mapBuilderValues2;
    }

    /* JADX INFO: renamed from: J */
    public final KeysItr m151335J() {
        return new KeysItr(this);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m151336P(Map.Entry entry) {
        Intrinsics.m151744j(entry, "entry");
        m151342q();
        int iM151305A = m151305A(entry.getKey());
        if (iM151305A < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.m151741g(objArr);
        if (!Intrinsics.m151739e(objArr[iM151305A], entry.getValue())) {
            return false;
        }
        m151314Q(iM151305A);
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m151337S(Object key) {
        m151342q();
        int iM151305A = m151305A(key);
        if (iM151305A < 0) {
            return false;
        }
        m151314Q(iM151305A);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m151338T(Object element) {
        m151342q();
        int iM151306B = m151306B(element);
        if (iM151306B < 0) {
            return false;
        }
        m151314Q(iM151306B);
        return true;
    }

    /* JADX INFO: renamed from: V */
    public final ValuesItr m151339V() {
        return new ValuesItr(this);
    }

    @Override // java.util.Map
    public void clear() {
        m151342q();
        int i3 = this.length - 1;
        if (i3 >= 0) {
            int i4 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i5 = iArr[i4];
                if (i5 >= 0) {
                    this.hashArray[i5] = 0;
                    iArr[i4] = -1;
                }
                if (i4 == i3) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        ListBuilderKt.m151301g(this.keysArray, 0, this.length);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            ListBuilderKt.m151301g(objArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        m151312N();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return m151305A(key) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return m151306B(value) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return m151331D();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        return other == this || ((other instanceof Map) && m151327w((Map) other));
    }

    @Override // java.util.Map
    public Object get(Object key) {
        int iM151305A = m151305A(key);
        if (iM151305A < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.m151741g(objArr);
        return objArr[iM151305A];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr entriesItrM151345z = m151345z();
        int iM151353l = 0;
        while (entriesItrM151345z.hasNext()) {
            iM151353l += entriesItrM151345z.m151353l();
        }
        return iM151353l;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return m151332F();
    }

    /* JADX INFO: renamed from: m */
    public final int m151340m(Object key) {
        m151342q();
        while (true) {
            int iM151308I = m151308I(key);
            int iH = RangesKt.m151907h(this.maxProbeDistance * 2, m151307E() / 2);
            int i3 = 0;
            while (true) {
                int i4 = this.hashArray[iM151308I];
                if (i4 <= 0) {
                    if (this.length >= m151330C()) {
                        m151329y(1);
                        break;
                    }
                    int i5 = this.length;
                    int i6 = i5 + 1;
                    this.length = i6;
                    this.keysArray[i5] = key;
                    this.presenceArray[i5] = iM151308I;
                    this.hashArray[iM151308I] = i6;
                    this.size = size() + 1;
                    m151312N();
                    if (i3 > this.maxProbeDistance) {
                        this.maxProbeDistance = i3;
                    }
                    return i5;
                }
                if (Intrinsics.m151739e(this.keysArray[i4 - 1], key)) {
                    return -i4;
                }
                i3++;
                if (i3 > iH) {
                    m151313O(m151307E() * 2);
                    break;
                }
                iM151308I = iM151308I == 0 ? m151307E() - 1 : iM151308I - 1;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final Map m151341p() {
        m151342q();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = f175616q;
        Intrinsics.m151742h(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        m151342q();
        int iM151340m = m151340m(key);
        Object[] objArrM151325o = m151325o();
        if (iM151340m >= 0) {
            objArrM151325o[iM151340m] = value;
            return null;
        }
        int i3 = (-iM151340m) - 1;
        Object obj = objArrM151325o[i3];
        objArrM151325o[i3] = value;
        return obj;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        Intrinsics.m151744j(from, "from");
        m151342q();
        m151309K(from.entrySet());
    }

    /* JADX INFO: renamed from: q */
    public final void m151342q() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        m151342q();
        int iM151305A = m151305A(key);
        if (iM151305A < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.m151741g(objArr);
        Object obj = objArr[iM151305A];
        m151314Q(iM151305A);
        return obj;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m151343t(Collection m2) {
        Intrinsics.m151744j(m2, "m");
        for (Object obj : m2) {
            if (obj != null) {
                try {
                    if (!m151344u((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        EntriesItr entriesItrM151345z = m151345z();
        int i3 = 0;
        while (entriesItrM151345z.hasNext()) {
            if (i3 > 0) {
                sb.append(", ");
            }
            entriesItrM151345z.m151352k(sb);
            i3++;
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m151344u(Map.Entry entry) {
        Intrinsics.m151744j(entry, "entry");
        int iM151305A = m151305A(entry.getKey());
        if (iM151305A < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        Intrinsics.m151741g(objArr);
        return Intrinsics.m151739e(objArr[iM151305A], entry.getValue());
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m151334H();
    }

    /* JADX INFO: renamed from: z */
    public final EntriesItr m151345z() {
        return new EntriesItr(this);
    }
}
