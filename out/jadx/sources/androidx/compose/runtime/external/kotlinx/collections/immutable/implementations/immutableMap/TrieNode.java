package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b,\b\u0000\u0018\u0000 ]*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0004\u0081\u0001\u0082\u0001B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J3\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0002\u0010!J?\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J?\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b(\u0010)J?\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J5\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/JQ\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u00105JK\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107JS\u00108\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u00109J]\u0010@\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00028\u00002\u0006\u0010<\u001a\u00028\u00012\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00028\u00002\u0006\u0010?\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b@\u0010AJ-\u0010B\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010-JA\u0010C\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bC\u0010DJ%\u0010F\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bL\u0010MJ-\u0010N\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\bN\u0010OJ?\u0010P\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bP\u0010QJ%\u0010E\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010RJ9\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bS\u0010TJA\u0010U\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bU\u0010QJ?\u0010Y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010X\u001a\u00020W2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\bY\u0010ZJ[\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0004H\u0002¢\u0006\u0004\b]\u0010^J#\u0010_\u001a\u00020\u00132\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b_\u0010`JW\u0010b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bb\u0010cJ_\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0001\u0010dJ\u000f\u0010e\u001a\u00020\u0004H\u0000¢\u0006\u0004\be\u0010^J\u0017\u0010f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bf\u0010\u0015J\u0017\u0010g\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bi\u0010hJ#\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u0004H\u0000¢\u0006\u0004\bj\u0010GJ%\u0010l\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bl\u0010mJ'\u0010n\u001a\u0004\u0018\u00018\u00012\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bn\u0010oJQ\u0010p\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u00103\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bp\u0010qJ;\u0010r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\br\u0010sJM\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bt\u0010uJ3\u0010v\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bv\u0010wJG\u0010x\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bx\u0010yJO\u0010z\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bz\u0010uR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010CR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010|R5\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0000@BX\u0080\u000e¢\u0006\r\n\u0004\b4\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "K", "V", "", "", "dataMap", "nodeMap", "", "buffer", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "ownedBy", "<init>", "(II[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "(II[Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "c", "positionMask", "", "r", "(I)Z", "keyIndex", "t", "(I)Ljava/lang/Object;", "W", C14170v8.h.f104159W, "value", "s", "(ILjava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "owner", "B", "(ILjava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "mutator", "M", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "nodeIndex", "newNode", "U", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "L", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "S", "(II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "J", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "newKeyHash", "newKey", "newValue", "shift", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)[Ljava/lang/Object;", "v", "(IIILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "C", "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "u", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "R", "I", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "i", "j", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "A", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "f", "(Ljava/lang/Object;)Z", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "w", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "y", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "z", "otherNode", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "intersectionCounter", "x", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "F", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "e", "()I", "l", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)Z", "targetNode", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "m", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "(I)I", "O", "N", "keyHash", CampaignEx.JSON_KEY_AD_K, "(ILjava/lang/Object;I)Z", "o", "(ILjava/lang/Object;I)Ljava/lang/Object;", "E", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "P", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "D", "(ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Q", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "H", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "<set-?>", "[Ljava/lang/Object;", TtmlNode.TAG_P, "()[Ljava/lang/Object;", "Companion", "ModificationResult", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrieNode<K, V> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final int f25336f = 8;

    /* JADX INFO: renamed from: g */
    private static final TrieNode f25337g = new TrieNode(0, 0, new Object[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int dataMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int nodeMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutabilityOwnership ownedBy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object[] buffer;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "a", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TrieNode m16301a() {
            return TrieNode.f25337g;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "node", "", "sizeDelta", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;I)V", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "c", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class ModificationResult<K, V> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private TrieNode node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int sizeDelta;

        public ModificationResult(TrieNode trieNode, int i3) {
            this.node = trieNode;
            this.sizeDelta = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TrieNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getSizeDelta() {
            return this.sizeDelta;
        }

        /* JADX INFO: renamed from: c */
        public final void m16304c(TrieNode trieNode) {
            this.node = trieNode;
        }
    }

    public TrieNode(int i3, int i4, Object[] objArr) {
        this(i3, i4, objArr, null);
    }

    public TrieNode(int i3, int i4, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.dataMap = i3;
        this.nodeMap = i4;
        this.ownedBy = mutabilityOwnership;
        this.buffer = objArr;
    }

    /* JADX INFO: renamed from: A */
    private final TrieNode m16252A(int i3, PersistentHashMapBuilder mutator) {
        mutator.m16241o(mutator.size() - 1);
        mutator.m16239l(m16266W(i3));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new TrieNode(0, 0, TrieNodeKt.m16324h(this.buffer, i3), mutator.getOwnership());
        }
        this.buffer = TrieNodeKt.m16324h(this.buffer, i3);
        return this;
    }

    /* JADX INFO: renamed from: B */
    private final TrieNode m16253B(int positionMask, Object key, Object value, MutabilityOwnership owner) {
        int iM16297n = m16297n(positionMask);
        if (this.ownedBy != owner) {
            return new TrieNode(positionMask | this.dataMap, this.nodeMap, TrieNodeKt.m16323g(this.buffer, iM16297n, key, value), owner);
        }
        this.buffer = TrieNodeKt.m16323g(this.buffer, iM16297n, key, value);
        this.dataMap = positionMask | this.dataMap;
        return this;
    }

    /* JADX INFO: renamed from: C */
    private final TrieNode m16254C(int keyIndex, int positionMask, int newKeyHash, Object newKey, Object newValue, int shift, MutabilityOwnership owner) {
        if (this.ownedBy != owner) {
            return new TrieNode(this.dataMap ^ positionMask, positionMask | this.nodeMap, m16270d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner), owner);
        }
        this.buffer = m16270d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner);
        this.dataMap ^= positionMask;
        this.nodeMap |= positionMask;
        return this;
    }

    /* JADX INFO: renamed from: F */
    private final TrieNode m16255F(TrieNode otherNode, int positionMask, int shift, DeltaCounter intersectionCounter, PersistentHashMapBuilder mutator) {
        if (m16278r(positionMask)) {
            TrieNode trieNodeM16291N = m16291N(m16292O(positionMask));
            if (otherNode.m16278r(positionMask)) {
                return trieNodeM16291N.m16288E(otherNode.m16291N(otherNode.m16292O(positionMask)), shift + 5, intersectionCounter, mutator);
            }
            if (!otherNode.m16300q(positionMask)) {
                return trieNodeM16291N;
            }
            int iM16297n = otherNode.m16297n(positionMask);
            Object objM16280t = otherNode.m16280t(iM16297n);
            Object objM16266W = otherNode.m16266W(iM16297n);
            int size = mutator.size();
            TrieNode trieNodeM16287D = trieNodeM16291N.m16287D(objM16280t != null ? objM16280t.hashCode() : 0, objM16280t, objM16266W, shift + 5, mutator);
            if (mutator.size() != size) {
                return trieNodeM16287D;
            }
            intersectionCounter.m16444c(intersectionCounter.getCount() + 1);
            return trieNodeM16287D;
        }
        if (!otherNode.m16278r(positionMask)) {
            int iM16297n2 = m16297n(positionMask);
            Object objM16280t2 = m16280t(iM16297n2);
            Object objM16266W2 = m16266W(iM16297n2);
            int iM16297n3 = otherNode.m16297n(positionMask);
            Object objM16280t3 = otherNode.m16280t(iM16297n3);
            return m16281u(objM16280t2 != null ? objM16280t2.hashCode() : 0, objM16280t2, objM16266W2, objM16280t3 != null ? objM16280t3.hashCode() : 0, objM16280t3, otherNode.m16266W(iM16297n3), shift + 5, mutator.getOwnership());
        }
        TrieNode trieNodeM16291N2 = otherNode.m16291N(otherNode.m16292O(positionMask));
        if (m16300q(positionMask)) {
            int iM16297n4 = m16297n(positionMask);
            Object objM16280t4 = m16280t(iM16297n4);
            int i3 = shift + 5;
            if (!trieNodeM16291N2.m16295k(objM16280t4 != null ? objM16280t4.hashCode() : 0, objM16280t4, i3)) {
                return trieNodeM16291N2.m16287D(objM16280t4 != null ? objM16280t4.hashCode() : 0, objM16280t4, m16266W(iM16297n4), i3, mutator);
            }
            intersectionCounter.m16444c(intersectionCounter.getCount() + 1);
        }
        return trieNodeM16291N2;
    }

    /* JADX INFO: renamed from: I */
    private final TrieNode m16256I(int keyIndex, int positionMask, PersistentHashMapBuilder mutator) {
        mutator.m16241o(mutator.size() - 1);
        mutator.m16239l(m16266W(keyIndex));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new TrieNode(positionMask ^ this.dataMap, this.nodeMap, TrieNodeKt.m16324h(this.buffer, keyIndex), mutator.getOwnership());
        }
        this.buffer = TrieNodeKt.m16324h(this.buffer, keyIndex);
        this.dataMap ^= positionMask;
        return this;
    }

    /* JADX INFO: renamed from: J */
    private final TrieNode m16257J(int nodeIndex, int positionMask, MutabilityOwnership owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        if (this.ownedBy != owner) {
            return new TrieNode(this.dataMap, positionMask ^ this.nodeMap, TrieNodeKt.m16325i(objArr, nodeIndex), owner);
        }
        this.buffer = TrieNodeKt.m16325i(objArr, nodeIndex);
        this.nodeMap ^= positionMask;
        return this;
    }

    /* JADX INFO: renamed from: K */
    private final TrieNode m16258K(TrieNode targetNode, TrieNode newNode, int nodeIndex, int positionMask, MutabilityOwnership owner) {
        if (newNode == null) {
            return m16257J(nodeIndex, positionMask, owner);
        }
        return (this.ownedBy == owner || targetNode != newNode) ? m16259L(nodeIndex, newNode, owner) : this;
    }

    /* JADX INFO: renamed from: L */
    private final TrieNode m16259L(int nodeIndex, TrieNode newNode, MutabilityOwnership owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && newNode.buffer.length == 2 && newNode.nodeMap == 0) {
            newNode.dataMap = this.nodeMap;
            return newNode;
        }
        if (this.ownedBy == owner) {
            objArr[nodeIndex] = newNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[nodeIndex] = newNode;
        return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, owner);
    }

    /* JADX INFO: renamed from: M */
    private final TrieNode m16260M(int keyIndex, Object value, PersistentHashMapBuilder mutator) {
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[keyIndex + 1] = value;
            return this;
        }
        mutator.m16238k(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[keyIndex + 1] = value;
        return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: R */
    private final TrieNode m16261R(int keyIndex, int positionMask) {
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        return new TrieNode(positionMask ^ this.dataMap, this.nodeMap, TrieNodeKt.m16324h(objArr, keyIndex));
    }

    /* JADX INFO: renamed from: S */
    private final TrieNode m16262S(int nodeIndex, int positionMask) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        return new TrieNode(this.dataMap, positionMask ^ this.nodeMap, TrieNodeKt.m16325i(objArr, nodeIndex));
    }

    /* JADX INFO: renamed from: T */
    private final TrieNode m16263T(TrieNode targetNode, TrieNode newNode, int nodeIndex, int positionMask) {
        if (newNode == null) {
            return m16262S(nodeIndex, positionMask);
        }
        return targetNode != newNode ? m16264U(nodeIndex, positionMask, newNode) : this;
    }

    /* JADX INFO: renamed from: U */
    private final TrieNode m16264U(int nodeIndex, int positionMask, TrieNode newNode) {
        Object[] objArr = newNode.buffer;
        if (objArr.length != 2 || newNode.nodeMap != 0) {
            Object[] objArr2 = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[nodeIndex] = newNode;
            return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf);
        }
        if (this.buffer.length == 1) {
            newNode.dataMap = this.nodeMap;
            return newNode;
        }
        return new TrieNode(this.dataMap ^ positionMask, positionMask ^ this.nodeMap, TrieNodeKt.m16327k(this.buffer, nodeIndex, m16297n(positionMask), objArr[0], objArr[1]));
    }

    /* JADX INFO: renamed from: V */
    private final TrieNode m16265V(int keyIndex, Object value) {
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[keyIndex + 1] = value;
        return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf);
    }

    /* JADX INFO: renamed from: W */
    private final Object m16266W(int keyIndex) {
        return this.buffer[keyIndex + 1];
    }

    /* JADX INFO: renamed from: b */
    private final ModificationResult m16268b() {
        return new ModificationResult(this, 1);
    }

    /* JADX INFO: renamed from: c */
    private final ModificationResult m16269c() {
        return new ModificationResult(this, 0);
    }

    /* JADX INFO: renamed from: d */
    private final Object[] m16270d(int keyIndex, int positionMask, int newKeyHash, Object newKey, Object newValue, int shift, MutabilityOwnership owner) {
        Object objM16280t = m16280t(keyIndex);
        return TrieNodeKt.m16326j(this.buffer, keyIndex, m16292O(positionMask) + 1, m16281u(objM16280t != null ? objM16280t.hashCode() : 0, objM16280t, m16266W(keyIndex), newKeyHash, newKey, newValue, shift + 5, owner));
    }

    /* JADX INFO: renamed from: e */
    private final int m16271e() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i3 = iBitCount * 2; i3 < length; i3++) {
            iBitCount += m16291N(i3).m16271e();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m16272f(Object key) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.m151739e(key, this.buffer[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private final Object m16273g(Object key) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (!Intrinsics.m151739e(key, m16280t(first))) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return m16266W(first);
    }

    /* JADX INFO: renamed from: h */
    private final ModificationResult m16274h(Object key, Object value) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.m151739e(key, m16280t(first))) {
                if (first != last) {
                    first += step;
                }
            }
            if (value == m16266W(first)) {
                return null;
            }
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = value;
            return new TrieNode(0, 0, objArrCopyOf).m16269c();
        }
        return new TrieNode(0, 0, TrieNodeKt.m16323g(this.buffer, 0, key, value)).m16268b();
    }

    /* JADX INFO: renamed from: i */
    private final TrieNode m16275i(Object key) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.m151739e(key, m16280t(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return m16276j(first);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    private final TrieNode m16276j(int i3) {
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        return new TrieNode(0, 0, TrieNodeKt.m16324h(objArr, i3));
    }

    /* JADX INFO: renamed from: l */
    private final boolean m16277l(TrieNode otherNode) {
        if (this == otherNode) {
            return true;
        }
        if (this.nodeMap != otherNode.nodeMap || this.dataMap != otherNode.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.buffer[i3] != otherNode.buffer[i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m16278r(int positionMask) {
        return (positionMask & this.nodeMap) != 0;
    }

    /* JADX INFO: renamed from: s */
    private final TrieNode m16279s(int positionMask, Object key, Object value) {
        return new TrieNode(positionMask | this.dataMap, this.nodeMap, TrieNodeKt.m16323g(this.buffer, m16297n(positionMask), key, value));
    }

    /* JADX INFO: renamed from: t */
    private final Object m16280t(int keyIndex) {
        return this.buffer[keyIndex];
    }

    /* JADX INFO: renamed from: u */
    private final TrieNode m16281u(int keyHash1, Object key1, Object value1, int keyHash2, Object key2, Object value2, int shift, MutabilityOwnership owner) {
        if (shift > 30) {
            return new TrieNode(0, 0, new Object[]{key1, value1, key2, value2}, owner);
        }
        int iM16322f = TrieNodeKt.m16322f(keyHash1, shift);
        int iM16322f2 = TrieNodeKt.m16322f(keyHash2, shift);
        if (iM16322f != iM16322f2) {
            return new TrieNode((1 << iM16322f) | (1 << iM16322f2), 0, iM16322f < iM16322f2 ? new Object[]{key1, value1, key2, value2} : new Object[]{key2, value2, key1, value1}, owner);
        }
        return new TrieNode(0, 1 << iM16322f, new Object[]{m16281u(keyHash1, key1, value1, keyHash2, key2, value2, shift + 5, owner)}, owner);
    }

    /* JADX INFO: renamed from: v */
    private final TrieNode m16282v(int keyIndex, int positionMask, int newKeyHash, Object newKey, Object newValue, int shift) {
        return new TrieNode(this.dataMap ^ positionMask, positionMask | this.nodeMap, m16270d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, null));
    }

    /* JADX INFO: renamed from: w */
    private final TrieNode m16283w(Object key, Object value, PersistentHashMapBuilder mutator) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.m151739e(key, m16280t(first))) {
                if (first != last) {
                    first += step;
                }
            }
            mutator.m16239l(m16266W(first));
            if (this.ownedBy == mutator.getOwnership()) {
                this.buffer[first + 1] = value;
                return this;
            }
            mutator.m16238k(mutator.getModCount() + 1);
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = value;
            return new TrieNode(0, 0, objArrCopyOf, mutator.getOwnership());
        }
        mutator.m16241o(mutator.size() + 1);
        return new TrieNode(0, 0, TrieNodeKt.m16323g(this.buffer, 0, key, value), mutator.getOwnership());
    }

    /* JADX INFO: renamed from: x */
    private final TrieNode m16284x(TrieNode otherNode, DeltaCounter intersectionCounter, MutabilityOwnership owner) {
        CommonFunctionsKt.m16441a(this.nodeMap == 0);
        CommonFunctionsKt.m16441a(this.dataMap == 0);
        CommonFunctionsKt.m16441a(otherNode.nodeMap == 0);
        CommonFunctionsKt.m16441a(otherNode.dataMap == 0);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.buffer.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        int length = this.buffer.length;
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, otherNode.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (m16272f(otherNode.buffer[first])) {
                    intersectionCounter.m16444c(intersectionCounter.getCount() + 1);
                } else {
                    Object[] objArr2 = otherNode.buffer;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.buffer.length) {
            return this;
        }
        if (length == otherNode.buffer.length) {
            return otherNode;
        }
        if (length == objArrCopyOf.length) {
            return new TrieNode(0, 0, objArrCopyOf, owner);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.m151743i(objArrCopyOf2, "copyOf(this, newSize)");
        return new TrieNode(0, 0, objArrCopyOf2, owner);
    }

    /* JADX INFO: renamed from: y */
    private final TrieNode m16285y(Object key, PersistentHashMapBuilder mutator) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.m151739e(key, m16280t(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return m16252A(first, mutator);
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    private final TrieNode m16286z(Object key, Object value, PersistentHashMapBuilder mutator) {
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, this.buffer.length), 2);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (Intrinsics.m151739e(key, m16280t(first)) && Intrinsics.m151739e(value, m16266W(first))) {
                    return m16252A(first, mutator);
                }
                if (first != last) {
                    first += step;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: D */
    public final TrieNode m16287D(int keyHash, Object key, Object value, int shift, PersistentHashMapBuilder mutator) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            if (Intrinsics.m151739e(key, m16280t(iM16297n))) {
                mutator.m16239l(m16266W(iM16297n));
                return m16266W(iM16297n) == value ? this : m16260M(iM16297n, value, mutator);
            }
            mutator.m16241o(mutator.size() + 1);
            return m16254C(iM16297n, iM16322f, keyHash, key, value, shift, mutator.getOwnership());
        }
        if (!m16278r(iM16322f)) {
            mutator.m16241o(mutator.size() + 1);
            return m16253B(iM16322f, key, value, mutator.getOwnership());
        }
        int iM16292O = m16292O(iM16322f);
        TrieNode trieNodeM16291N = m16291N(iM16292O);
        TrieNode trieNodeM16283w = shift == 30 ? trieNodeM16291N.m16283w(key, value, mutator) : trieNodeM16291N.m16287D(keyHash, key, value, shift + 5, mutator);
        return trieNodeM16291N == trieNodeM16283w ? this : m16259L(iM16292O, trieNodeM16283w, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: E */
    public final TrieNode m16288E(TrieNode otherNode, int shift, DeltaCounter intersectionCounter, PersistentHashMapBuilder mutator) {
        if (this == otherNode) {
            intersectionCounter.m16443b(m16271e());
            return this;
        }
        if (shift > 30) {
            return m16284x(otherNode, intersectionCounter, mutator.getOwnership());
        }
        int i3 = this.nodeMap | otherNode.nodeMap;
        int i4 = this.dataMap;
        int i5 = otherNode.dataMap;
        int i6 = (i4 ^ i5) & (~i3);
        int i7 = i4 & i5;
        int i8 = i6;
        while (i7 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i7);
            if (Intrinsics.m151739e(m16280t(m16297n(iLowestOneBit)), otherNode.m16280t(otherNode.m16297n(iLowestOneBit)))) {
                i8 |= iLowestOneBit;
            } else {
                i3 |= iLowestOneBit;
            }
            i7 ^= iLowestOneBit;
        }
        int i9 = 0;
        if (!((i3 & i8) == 0)) {
            PreconditionsKt.m15369b("Check failed.");
        }
        TrieNode trieNode = (Intrinsics.m151739e(this.ownedBy, mutator.getOwnership()) && this.dataMap == i8 && this.nodeMap == i3) ? this : new TrieNode(i8, i3, new Object[(Integer.bitCount(i8) * 2) + Integer.bitCount(i3)]);
        int i10 = i3;
        int i11 = 0;
        while (i10 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i10);
            Object[] objArr = trieNode.buffer;
            objArr[(objArr.length - 1) - i11] = m16255F(otherNode, iLowestOneBit2, shift, intersectionCounter, mutator);
            i11++;
            i10 ^= iLowestOneBit2;
        }
        while (i8 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i8);
            int i12 = i9 * 2;
            if (otherNode.m16300q(iLowestOneBit3)) {
                int iM16297n = otherNode.m16297n(iLowestOneBit3);
                trieNode.buffer[i12] = otherNode.m16280t(iM16297n);
                trieNode.buffer[i12 + 1] = otherNode.m16266W(iM16297n);
                if (m16300q(iLowestOneBit3)) {
                    intersectionCounter.m16444c(intersectionCounter.getCount() + 1);
                }
            } else {
                int iM16297n2 = m16297n(iLowestOneBit3);
                trieNode.buffer[i12] = m16280t(iM16297n2);
                trieNode.buffer[i12 + 1] = m16266W(iM16297n2);
            }
            i9++;
            i8 ^= iLowestOneBit3;
        }
        if (m16277l(trieNode)) {
            return this;
        }
        return otherNode.m16277l(trieNode) ? otherNode : trieNode;
    }

    /* JADX INFO: renamed from: G */
    public final TrieNode m16289G(int keyHash, Object key, int shift, PersistentHashMapBuilder mutator) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            return Intrinsics.m151739e(key, m16280t(iM16297n)) ? m16256I(iM16297n, iM16322f, mutator) : this;
        }
        if (!m16278r(iM16322f)) {
            return this;
        }
        int iM16292O = m16292O(iM16322f);
        TrieNode trieNodeM16291N = m16291N(iM16292O);
        return m16258K(trieNodeM16291N, shift == 30 ? trieNodeM16291N.m16285y(key, mutator) : trieNodeM16291N.m16289G(keyHash, key, shift + 5, mutator), iM16292O, iM16322f, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: H */
    public final TrieNode m16290H(int keyHash, Object key, Object value, int shift, PersistentHashMapBuilder mutator) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            return (Intrinsics.m151739e(key, m16280t(iM16297n)) && Intrinsics.m151739e(value, m16266W(iM16297n))) ? m16256I(iM16297n, iM16322f, mutator) : this;
        }
        if (!m16278r(iM16322f)) {
            return this;
        }
        int iM16292O = m16292O(iM16322f);
        TrieNode trieNodeM16291N = m16291N(iM16292O);
        return m16258K(trieNodeM16291N, shift == 30 ? trieNodeM16291N.m16286z(key, value, mutator) : trieNodeM16291N.m16290H(keyHash, key, value, shift + 5, mutator), iM16292O, iM16322f, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: N */
    public final TrieNode m16291N(int nodeIndex) {
        Object obj = this.buffer[nodeIndex];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (TrieNode) obj;
    }

    /* JADX INFO: renamed from: O */
    public final int m16292O(int positionMask) {
        return (this.buffer.length - 1) - Integer.bitCount((positionMask - 1) & this.nodeMap);
    }

    /* JADX INFO: renamed from: P */
    public final ModificationResult m16293P(int keyHash, Object key, Object value, int shift) {
        ModificationResult modificationResultM16293P;
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            if (!Intrinsics.m151739e(key, m16280t(iM16297n))) {
                return m16282v(iM16297n, iM16322f, keyHash, key, value, shift).m16268b();
            }
            if (m16266W(iM16297n) == value) {
                return null;
            }
            return m16265V(iM16297n, value).m16269c();
        }
        if (!m16278r(iM16322f)) {
            return m16279s(iM16322f, key, value).m16268b();
        }
        int iM16292O = m16292O(iM16322f);
        TrieNode trieNodeM16291N = m16291N(iM16292O);
        if (shift == 30) {
            modificationResultM16293P = trieNodeM16291N.m16274h(key, value);
            if (modificationResultM16293P == null) {
                return null;
            }
        } else {
            modificationResultM16293P = trieNodeM16291N.m16293P(keyHash, key, value, shift + 5);
            if (modificationResultM16293P == null) {
                return null;
            }
        }
        modificationResultM16293P.m16304c(m16264U(iM16292O, iM16322f, modificationResultM16293P.getNode()));
        return modificationResultM16293P;
    }

    /* JADX INFO: renamed from: Q */
    public final TrieNode m16294Q(int keyHash, Object key, int shift) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            return Intrinsics.m151739e(key, m16280t(iM16297n)) ? m16261R(iM16297n, iM16322f) : this;
        }
        if (!m16278r(iM16322f)) {
            return this;
        }
        int iM16292O = m16292O(iM16322f);
        TrieNode trieNodeM16291N = m16291N(iM16292O);
        return m16263T(trieNodeM16291N, shift == 30 ? trieNodeM16291N.m16275i(key) : trieNodeM16291N.m16294Q(keyHash, key, shift + 5), iM16292O, iM16322f);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m16295k(int keyHash, Object key, int shift) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            return Intrinsics.m151739e(key, m16280t(m16297n(iM16322f)));
        }
        if (!m16278r(iM16322f)) {
            return false;
        }
        TrieNode trieNodeM16291N = m16291N(m16292O(iM16322f));
        return shift == 30 ? trieNodeM16291N.m16272f(key) : trieNodeM16291N.m16295k(keyHash, key, shift + 5);
    }

    /* JADX INFO: renamed from: m */
    public final int m16296m() {
        return Integer.bitCount(this.dataMap);
    }

    /* JADX INFO: renamed from: n */
    public final int m16297n(int positionMask) {
        return Integer.bitCount((positionMask - 1) & this.dataMap) * 2;
    }

    /* JADX INFO: renamed from: o */
    public final Object m16298o(int keyHash, Object key, int shift) {
        int iM16322f = 1 << TrieNodeKt.m16322f(keyHash, shift);
        if (m16300q(iM16322f)) {
            int iM16297n = m16297n(iM16322f);
            if (Intrinsics.m151739e(key, m16280t(iM16297n))) {
                return m16266W(iM16297n);
            }
            return null;
        }
        if (!m16278r(iM16322f)) {
            return null;
        }
        TrieNode trieNodeM16291N = m16291N(m16292O(iM16322f));
        return shift == 30 ? trieNodeM16291N.m16273g(key) : trieNodeM16291N.m16298o(keyHash, key, shift + 5);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m16300q(int positionMask) {
        return (positionMask & this.dataMap) != 0;
    }
}
