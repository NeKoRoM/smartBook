package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b%\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a/\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\t\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\r\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0011\u001a\u00020\u0004*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0015\u001a\u00020\u0004*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0004*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001c\u0010\u001c\u001a\u00020\u0004*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010 \u001a\u00020\u0010*\u00020\u000f¢\u0006\u0004\b \u0010!\u001a\u0011\u0010$\u001a\u00020#*\u00020\"¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b&\u0010\u001f\u001a)\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010'\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010*\u001a\u0004\u0018\u00010\u0010*\u00020\u000f2\u0006\u0010'\u001a\u00020\u0010¢\u0006\u0004\b*\u0010+\u001a,\u0010,\u001a\u00020\u0010\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020\u0010*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b.\u0010/\u001a\u0019\u00100\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b2\u00103\u001a\u0019\u00104\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b6\u00107\u001a\u0019\u00108\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001b¢\u0006\u0004\b8\u00109\u001a\u001f\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b:\u0010\u001f\u001a\u0011\u0010;\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0004\b;\u0010!\u001a,\u0010<\u001a\u00020\u0010\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b<\u0010-\u001a\u0019\u0010=\u001a\u00020\u0010*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b=\u0010/\u001a\u0019\u0010>\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b>\u00101\u001a\u0019\u0010?\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b?\u00103\u001a\u0019\u0010@\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b@\u00105\u001a\u0019\u0010A\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\bA\u00107\u001a\u0019\u0010B\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001b¢\u0006\u0004\bB\u00109\u001a!\u0010C\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bC\u0010\u001f\u001a\u001f\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bD\u0010\u001f\u001a\u0011\u0010E\u001a\u00020\u001b*\u00020\u001a¢\u0006\u0004\bE\u0010F\u001a!\u0010G\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bG\u0010\u001f\u001a-\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010H\u001a\u00020\u0010¢\u0006\u0004\bJ\u0010K\u001a+\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\b\b\u0000\u0010\u0001*\u00020L*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\bM\u0010N\u001a?\u0010R\u001a\u00028\u0000\"\u0010\b\u0000\u0010P*\n\u0012\u0006\b\u0000\u0012\u00028\u00010O\"\b\b\u0001\u0010\u0001*\u00020L*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00022\u0006\u0010Q\u001a\u00028\u0000¢\u0006\u0004\bR\u0010S\u001a-\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010W\u001a\u0019\u0010X\u001a\u00020\u0007*\u00020\u00072\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bX\u0010Y\u001a-\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010H\u001a\u00020\u0010¢\u0006\u0004\bZ\u0010K\u001a-\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010H\u001a\u00020\u0010¢\u0006\u0004\b[\u0010K\u001a%\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b\\\u0010N\u001aC\u0010`\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u001a\u0010_\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000]j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`^¢\u0006\u0004\b`\u0010a\u001aA\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u001a\u0010_\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000]j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`^¢\u0006\u0004\bb\u0010c\u001a9\u0010d\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u0010P*\n\u0012\u0006\b\u0000\u0012\u00028\u00000O*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010Q\u001a\u00028\u0001¢\u0006\u0004\bd\u0010S\u001a+\u0010e\u001a\u00028\u0000\"\u0010\b\u0000\u0010P*\n\u0012\u0006\b\u0000\u0012\u00020\u00100O*\u00020\u000f2\u0006\u0010Q\u001a\u00028\u0000¢\u0006\u0004\be\u0010f\u001a/\u0010i\u001a\u0012\u0012\u0004\u0012\u00028\u00000gj\b\u0012\u0004\u0012\u00028\u0000`h\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bi\u0010j\u001a!\u0010k\u001a\u0012\u0012\u0004\u0012\u00020\u00100gj\b\u0012\u0004\u0012\u00020\u0010`h*\u00020\u000f¢\u0006\u0004\bk\u0010l\u001a%\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000I\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bm\u0010N\u001a\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\b0I*\u00020\u0007¢\u0006\u0004\bn\u0010o\u001a\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\f0I*\u00020\u000b¢\u0006\u0004\bp\u0010q\u001a\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00100I*\u00020\u000f¢\u0006\u0004\br\u0010s\u001a\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00140I*\u00020\u0013¢\u0006\u0004\bt\u0010u\u001a\u0017\u0010v\u001a\b\u0012\u0004\u0012\u00020#0I*\u00020\"¢\u0006\u0004\bv\u0010w\u001a\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020y0I*\u00020x¢\u0006\u0004\bz\u0010{\u001a\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00040I*\u00020\u0017¢\u0006\u0004\b|\u0010}\u001a\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001b0I*\u00020\u001a¢\u0006\u0004\b~\u0010\u007f\u001a(\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0080\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0005\b\u0081\u0001\u0010N\u001a\u001a\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0080\u0001*\u00020\u0007¢\u0006\u0005\b\u0082\u0001\u0010o\u001a\u001a\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\f0\u0080\u0001*\u00020\u000b¢\u0006\u0005\b\u0083\u0001\u0010q\u001a\u001a\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u0080\u0001*\u00020\u000f¢\u0006\u0005\b\u0084\u0001\u0010s\u001a\u001a\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0080\u0001*\u00020\u0013¢\u0006\u0005\b\u0085\u0001\u0010u\u001a\u001a\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0080\u0001*\u00020\"¢\u0006\u0005\b\u0086\u0001\u0010w\u001a\u001a\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020y0\u0080\u0001*\u00020x¢\u0006\u0005\b\u0087\u0001\u0010{\u001a\u001a\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0080\u0001*\u00020\u0017¢\u0006\u0005\b\u0088\u0001\u0010}\u001a\u001a\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u0080\u0001*\u00020\u001a¢\u0006\u0005\b\u0089\u0001\u0010\u007f\u001a)\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008a\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001aK\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010I\"\u0004\b\u0000\u0010\u0001\"\u0005\b\u0001\u0010\u008d\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0014\u0010\u008f\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008e\u0001H\u0086\bø\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a0\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u0093\u00010\u0092\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0015\u0010\u0096\u0001\u001a\u00020\u0010*\u00020\u000fH\u0007¢\u0006\u0005\b\u0096\u0001\u0010!\u001a \u0010\u0097\u0001\u001a\u0004\u0018\u00010#*\n\u0012\u0006\b\u0001\u0012\u00020#0\u0002H\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0015\u0010\u0099\u0001\u001a\u00020\u0010*\u00020\u000fH\u0007¢\u0006\u0005\b\u0099\u0001\u0010!\u001a \u0010\u009a\u0001\u001a\u0004\u0018\u00010#*\n\u0012\u0006\b\u0001\u0012\u00020#0\u0002H\u0007¢\u0006\u0006\b\u009a\u0001\u0010\u0098\u0001\u001a\u0018\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0007¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001aP\u0010\u009f\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u009e\u00010I\"\u0004\b\u0000\u0010\u0001\"\u0005\b\u0001\u0010\u008d\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u000f\u0010\u009d\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0092\u0001\u0010«\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u000f\b\u0001\u0010£\u0001*\b0¡\u0001j\u0003`¢\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0007\u0010¤\u0001\u001a\u00028\u00012\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010§\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010¨\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00102\n\b\u0002\u0010ª\u0001\u001a\u00030¥\u00012\u0019\b\u0002\u0010\u008f\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010\u008e\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001a\u0084\u0001\u0010\u00ad\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u0010£\u0001*\b0¡\u0001j\u0003`¢\u0001*\u00020\u00072\u0007\u0010¤\u0001\u001a\u00028\u00002\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010§\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010¨\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00102\n\b\u0002\u0010ª\u0001\u001a\u00030¥\u00012\u0019\b\u0002\u0010\u008f\u0001\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010\u008e\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001ay\u0010°\u0001\u001a\u00030¯\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010§\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010¨\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00102\n\b\u0002\u0010ª\u0001\u001a\u00030¥\u00012\u0019\b\u0002\u0010\u008f\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010\u008e\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001\u001ak\u0010²\u0001\u001a\u00030¯\u0001*\u00020\u00072\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010§\u0001\u001a\u00030¥\u00012\n\b\u0002\u0010¨\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00102\n\b\u0002\u0010ª\u0001\u001a\u00030¥\u00012\u0019\b\u0002\u0010\u008f\u0001\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010\u008e\u0001¢\u0006\u0006\b²\u0001\u0010³\u0001\u001a)\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0092\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b´\u0001\u0010\u0095\u0001\u001a\u001b\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u0092\u0001*\u00020\u000f¢\u0006\u0006\bµ\u0001\u0010¶\u0001\u001a\u001b\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0092\u0001*\u00020\u0013¢\u0006\u0006\b·\u0001\u0010¸\u0001\u001a\u001b\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0092\u0001*\u00020\"¢\u0006\u0006\b¹\u0001\u0010º\u0001\u001a\u001b\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020y0\u0092\u0001*\u00020x¢\u0006\u0006\b»\u0001\u0010¼\u0001\u001a)\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000½\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a\u0013\u0010À\u0001\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0005\bÀ\u0001\u0010!\"%\u0010U\u001a\u00020T\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00028F¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0017\u0010U\u001a\u00020T*\u00020\u000f8F¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"&\u0010Ç\u0001\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00028F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0017\u0010Ç\u0001\u001a\u00020\u0010*\u00020\u000f8F¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010!\"\u0018\u0010Ç\u0001\u001a\u00020\u0010*\u00020\u00138F¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0018\u0010Ç\u0001\u001a\u00020\u0010*\u00020\"8F¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Í\u0001"}, m150671d2 = {"Lkotlin/internal/OnlyInputTypes;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "element", "", "h0", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "d0", "([BB)Z", "", "", "i0", "([SS)Z", "", "", "f0", "([II)Z", "", "", "g0", "([JJ)Z", "", "j0", "([ZZ)Z", "", "", "e0", "([CC)Z", "p0", "([Ljava/lang/Object;)Ljava/lang/Object;", "o0", "([I)I", "", "", "n0", "([F)F", "q0", "index", "y0", "([Ljava/lang/Object;I)Ljava/lang/Object;", "x0", "([II)Ljava/lang/Integer;", "D0", "([Ljava/lang/Object;Ljava/lang/Object;)I", "z0", "([BB)I", "E0", "([SS)I", "B0", "([II)I", "C0", "([JJ)I", "F0", "([ZZ)I", "A0", "([CC)I", "O0", "N0", "T0", "P0", "U0", "R0", "S0", "V0", "Q0", "W0", "f1", "e1", "([C)C", "g1", C13832nb.f102296q, "", "k0", "([Ljava/lang/Object;I)Ljava/util/List;", "", "l0", "([Ljava/lang/Object;)Ljava/util/List;", "", "C", "destination", "m0", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "Lkotlin/ranges/IntRange;", "indices", "h1", "([Ljava/lang/Object;Lkotlin/ranges/IntRange;)Ljava/util/List;", "i1", "([BLkotlin/ranges/IntRange;)[B", "m1", "n1", "d1", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "j1", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "k1", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "p1", "o1", "([ILjava/util/Collection;)Ljava/util/Collection;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "r1", "([Ljava/lang/Object;)Ljava/util/HashSet;", "q1", "([I)Ljava/util/HashSet;", "y1", "s1", "([B)Ljava/util/List;", "z1", "([S)Ljava/util/List;", "w1", "([I)Ljava/util/List;", "x1", "([J)Ljava/util/List;", "v1", "([F)Ljava/util/List;", "", "", "u1", "([D)Ljava/util/List;", "A1", "([Z)Ljava/util/List;", "t1", "([C)Ljava/util/List;", "", "H1", "B1", "I1", "F1", "G1", "E1", "D1", "J1", "C1", "", "K1", "([Ljava/lang/Object;)Ljava/util/Set;", "R", "Lkotlin/Function1;", "transform", "X0", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Lkotlin/collections/IndexedValue;", "L1", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "Z0", "Y0", "([Ljava/lang/Float;)Ljava/lang/Float;", "c1", "a1", "b1", "([I)Ljava/lang/Integer;", "other", "Lkotlin/Pair;", "M1", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "H0", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "G0", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "K0", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "J0", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "b0", "Z", "([I)Ljava/lang/Iterable;", "a0", "([J)Ljava/lang/Iterable;", "Y", "([F)Ljava/lang/Iterable;", "X", "([D)Ljava/lang/Iterable;", "Lkotlin/sequences/Sequence;", "c0", "([Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "l1", "s0", "([Ljava/lang/Object;)Lkotlin/ranges/IntRange;", "r0", "([I)Lkotlin/ranges/IntRange;", "w0", "([Ljava/lang/Object;)I", "lastIndex", "u0", "v0", "([J)I", "t0", "([F)I", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
public class ArraysKt___ArraysKt extends ArraysKt___ArraysJvmKt {
    /* JADX INFO: renamed from: A0 */
    public static int m150922A0(char[] cArr, char c3) {
        Intrinsics.m151744j(cArr, "<this>");
        int length = cArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (c3 == cArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: A1 */
    public static List m150923A1(boolean[] zArr) {
        Intrinsics.m151744j(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? m150941J1(zArr) : CollectionsKt.m151033e(Boolean.valueOf(zArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: B0 */
    public static int m150924B0(int[] iArr, int i3) {
        Intrinsics.m151744j(iArr, "<this>");
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (i3 == iArr[i4]) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: B1 */
    public static final List m150925B1(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b3 : bArr) {
            arrayList.add(Byte.valueOf(b3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C0 */
    public static int m150926C0(long[] jArr, long j3) {
        Intrinsics.m151744j(jArr, "<this>");
        int length = jArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (j3 == jArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C1 */
    public static final List m150927C1(char[] cArr) {
        Intrinsics.m151744j(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c3 : cArr) {
            arrayList.add(Character.valueOf(c3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D0 */
    public static int m150928D0(Object[] objArr, Object obj) {
        Intrinsics.m151744j(objArr, "<this>");
        int i3 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i3 < length) {
                if (objArr[i3] == null) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i3 < length2) {
            if (Intrinsics.m151739e(obj, objArr[i3])) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D1 */
    public static final List m150929D1(double[] dArr) {
        Intrinsics.m151744j(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d3 : dArr) {
            arrayList.add(Double.valueOf(d3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E0 */
    public static int m150930E0(short[] sArr, short s2) {
        Intrinsics.m151744j(sArr, "<this>");
        int length = sArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (s2 == sArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: E1 */
    public static final List m150931E1(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f3 : fArr) {
            arrayList.add(Float.valueOf(f3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F0 */
    public static final int m150932F0(boolean[] zArr, boolean z2) {
        Intrinsics.m151744j(zArr, "<this>");
        int length = zArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (z2 == zArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: F1 */
    public static List m150933F1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Appendable m150934G0(byte[] bArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        buffer.append(prefix);
        int i4 = 0;
        for (byte b3 : bArr) {
            i4++;
            if (i4 > 1) {
                buffer.append(separator);
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            }
            if (function1 != null) {
                buffer.append((CharSequence) function1.invoke(Byte.valueOf(b3)));
            } else {
                buffer.append(String.valueOf((int) b3));
            }
        }
        if (i3 >= 0 && i4 > i3) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: G1 */
    public static final List m150935G1(long[] jArr) {
        Intrinsics.m151744j(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j3 : jArr) {
            arrayList.add(Long.valueOf(j3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Appendable m150936H0(Object[] objArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        buffer.append(prefix);
        int i4 = 0;
        for (Object obj : objArr) {
            i4++;
            if (i4 > 1) {
                buffer.append(separator);
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            }
            StringsKt.m157934a(buffer, obj, function1);
        }
        if (i3 >= 0 && i4 > i3) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: H1 */
    public static List m150937H1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return new ArrayList(CollectionsKt__CollectionsKt.m151037i(objArr));
    }

    /* JADX INFO: renamed from: I1 */
    public static final List m150939I1(short[] sArr) {
        Intrinsics.m151744j(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s2 : sArr) {
            arrayList.add(Short.valueOf(s2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public static final String m150940J0(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        String string = ((StringBuilder) m150934G0(bArr, new StringBuilder(), separator, prefix, postfix, i3, truncated, function1)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: J1 */
    public static final List m150941J1(boolean[] zArr) {
        Intrinsics.m151744j(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z2 : zArr) {
            arrayList.add(Boolean.valueOf(z2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public static String m150942K0(Object[] objArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        String string = ((StringBuilder) m150936H0(objArr, new StringBuilder(), separator, prefix, postfix, i3, truncated, function1)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: K1 */
    public static Set m150943K1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) ArraysKt.m150995p1(objArr, new LinkedHashSet(MapsKt.m151195f(objArr.length))) : SetsKt.m151241d(objArr[0]);
        }
        return SetsKt.m151242e();
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ String m150944L0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, Function1 function1, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i4 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i4 & 4) == 0 ? charSequence3 : "";
        int i5 = (i4 & 8) != 0 ? -1 : i3;
        if ((i4 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i4 & 32) != 0) {
            function1 = null;
        }
        return m150940J0(bArr, charSequence, charSequence5, charSequence6, i5, charSequence7, function1);
    }

    /* JADX INFO: renamed from: L1 */
    public static Iterable m150945L1(final Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return new IndexingIterable(new Function0<Iterator<Object>>() { // from class: kotlin.collections.ArraysKt___ArraysKt$withIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Iterator invoke() {
                return ArrayIteratorKt.m151696a(objArr);
            }
        });
    }

    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ String m150946M0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, Function1 function1, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i4 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i4 & 4) == 0 ? charSequence3 : "";
        int i5 = (i4 & 8) != 0 ? -1 : i3;
        if ((i4 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i4 & 32) != 0) {
            function1 = null;
        }
        return ArraysKt.m150942K0(objArr, charSequence, charSequence5, charSequence6, i5, charSequence7, function1);
    }

    /* JADX INFO: renamed from: M1 */
    public static List m150947M1(Object[] objArr, Object[] other) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i3 = 0; i3 < iMin; i3++) {
            arrayList.add(TuplesKt.m150704a(objArr[i3], other[i3]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public static int m150948N0(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[ArraysKt.m151004u0(iArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: O0 */
    public static Object m150949O0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[ArraysKt.m151008w0(objArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: P0 */
    public static int m150950P0(byte[] bArr, byte b3) {
        Intrinsics.m151744j(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (b3 == bArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final int m150951Q0(char[] cArr, char c3) {
        Intrinsics.m151744j(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (c3 == cArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: R0 */
    public static int m150952R0(int[] iArr, int i3) {
        Intrinsics.m151744j(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i4 = length - 1;
                if (i3 == iArr[length]) {
                    return length;
                }
                if (i4 >= 0) {
                    length = i4;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S0 */
    public static int m150953S0(long[] jArr, long j3) {
        Intrinsics.m151744j(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (j3 == jArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: T0 */
    public static int m150954T0(Object[] objArr, Object obj) {
        Intrinsics.m151744j(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i3 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i3 >= 0) {
                        length = i3;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i4 = length2 - 1;
                    if (Intrinsics.m151739e(obj, objArr[length2])) {
                        return length2;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    length2 = i4;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: U0 */
    public static int m150955U0(short[] sArr, short s2) {
        Intrinsics.m151744j(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (s2 == sArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: V0 */
    public static final int m150956V0(boolean[] zArr, boolean z2) {
        Intrinsics.m151744j(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (z2 == zArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: W0 */
    public static Object m150957W0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[objArr.length - 1];
    }

    /* JADX INFO: renamed from: X */
    public static Iterable m150958X(double[] dArr) {
        Intrinsics.m151744j(dArr, "<this>");
        return dArr.length == 0 ? CollectionsKt.m151042n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$7(dArr);
    }

    /* JADX INFO: renamed from: X0 */
    public static List m150959X0(Object[] objArr, Function1 transform) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(transform, "transform");
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(transform.invoke(obj));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Y */
    public static Iterable m150960Y(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        return fArr.length == 0 ? CollectionsKt.m151042n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$6(fArr);
    }

    /* JADX INFO: renamed from: Y0 */
    public static Float m150961Y0(Float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int iW0 = ArraysKt.m151008w0(fArr);
        int i3 = 1;
        if (1 <= iW0) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, fArr[i3].floatValue());
                if (i3 == iW0) {
                    break;
                }
                i3++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: Z */
    public static Iterable m150962Z(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        return iArr.length == 0 ? CollectionsKt.m151042n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$4(iArr);
    }

    /* JADX INFO: renamed from: Z0 */
    public static int m150963Z0(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i3 = iArr[0];
        int iU0 = ArraysKt.m151004u0(iArr);
        int i4 = 1;
        if (1 <= iU0) {
            while (true) {
                int i5 = iArr[i4];
                if (i3 < i5) {
                    i3 = i5;
                }
                if (i4 == iU0) {
                    break;
                }
                i4++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a0 */
    public static Iterable m150964a0(long[] jArr) {
        Intrinsics.m151744j(jArr, "<this>");
        return jArr.length == 0 ? CollectionsKt.m151042n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$5(jArr);
    }

    /* JADX INFO: renamed from: a1 */
    public static Float m150965a1(Float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int iW0 = ArraysKt.m151008w0(fArr);
        int i3 = 1;
        if (1 <= iW0) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, fArr[i3].floatValue());
                if (i3 == iW0) {
                    break;
                }
                i3++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: b0 */
    public static Iterable m150966b0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return objArr.length == 0 ? CollectionsKt.m151042n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(objArr);
    }

    /* JADX INFO: renamed from: b1 */
    public static Integer m150967b1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i3 = iArr[0];
        int iU0 = ArraysKt.m151004u0(iArr);
        int i4 = 1;
        if (1 <= iU0) {
            while (true) {
                int i5 = iArr[i4];
                if (i3 > i5) {
                    i3 = i5;
                }
                if (i4 == iU0) {
                    break;
                }
                i4++;
            }
        }
        return Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: c0 */
    public static Sequence m150968c0(final Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return objArr.length == 0 ? SequencesKt.m157781e() : new Sequence<Object>() { // from class: kotlin.collections.ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator */
            public Iterator getF182958a() {
                return ArrayIteratorKt.m151696a(objArr);
            }
        };
    }

    /* JADX INFO: renamed from: c1 */
    public static int m150969c1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i3 = iArr[0];
        int iU0 = ArraysKt.m151004u0(iArr);
        int i4 = 1;
        if (1 <= iU0) {
            while (true) {
                int i5 = iArr[i4];
                if (i3 > i5) {
                    i3 = i5;
                }
                if (i4 == iU0) {
                    break;
                }
                i4++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m150970d0(byte[] bArr, byte b3) {
        Intrinsics.m151744j(bArr, "<this>");
        return ArraysKt.m151014z0(bArr, b3) >= 0;
    }

    /* JADX INFO: renamed from: d1 */
    public static List m150971d1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length == 0) {
            return CollectionsKt.m151042n();
        }
        List listH1 = ArraysKt.m150937H1(objArr);
        CollectionsKt.m151085d0(listH1);
        return listH1;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m150972e0(char[] cArr, char c3) {
        Intrinsics.m151744j(cArr, "<this>");
        return ArraysKt.m150922A0(cArr, c3) >= 0;
    }

    /* JADX INFO: renamed from: e1 */
    public static char m150973e1(char[] cArr) {
        Intrinsics.m151744j(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m150974f0(int[] iArr, int i3) {
        Intrinsics.m151744j(iArr, "<this>");
        return ArraysKt.m150924B0(iArr, i3) >= 0;
    }

    /* JADX INFO: renamed from: f1 */
    public static Object m150975f1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m150976g0(long[] jArr, long j3) {
        Intrinsics.m151744j(jArr, "<this>");
        return ArraysKt.m150926C0(jArr, j3) >= 0;
    }

    /* JADX INFO: renamed from: g1 */
    public static Object m150977g1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m150978h0(Object[] objArr, Object obj) {
        Intrinsics.m151744j(objArr, "<this>");
        return ArraysKt.m150928D0(objArr, obj) >= 0;
    }

    /* JADX INFO: renamed from: h1 */
    public static List m150979h1(Object[] objArr, IntRange indices) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(indices, "indices");
        return indices.isEmpty() ? CollectionsKt.m151042n() : ArraysKt.m150870g(ArraysKt.m150884u(objArr, indices.getStart().intValue(), indices.mo27675d().intValue() + 1));
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m150980i0(short[] sArr, short s2) {
        Intrinsics.m151744j(sArr, "<this>");
        return ArraysKt.m150930E0(sArr, s2) >= 0;
    }

    /* JADX INFO: renamed from: i1 */
    public static byte[] m150981i1(byte[] bArr, IntRange indices) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(indices, "indices");
        return indices.isEmpty() ? new byte[0] : ArraysKt.m150883t(bArr, indices.getStart().intValue(), indices.mo27675d().intValue() + 1);
    }

    /* JADX INFO: renamed from: j0 */
    public static final boolean m150982j0(boolean[] zArr, boolean z2) {
        Intrinsics.m151744j(zArr, "<this>");
        return m150932F0(zArr, z2) >= 0;
    }

    /* JADX INFO: renamed from: j1 */
    public static final Object[] m150983j1(Object[] objArr, Comparator comparator) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
        ArraysKt___ArraysJvmKt.m150861P(objArrCopyOf, comparator);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: k0 */
    public static List m150984k0(Object[] objArr, int i3) {
        Intrinsics.m151744j(objArr, "<this>");
        if (i3 >= 0) {
            return m150991n1(objArr, RangesKt.m151903d(objArr.length - i3, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: k1 */
    public static List m150985k1(Object[] objArr, Comparator comparator) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        return ArraysKt.m150870g(m150983j1(objArr, comparator));
    }

    /* JADX INFO: renamed from: l0 */
    public static List m150986l0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return (List) m150988m0(objArr, new ArrayList());
    }

    /* JADX INFO: renamed from: l1 */
    public static int m150987l1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Collection m150988m0(Object[] objArr, Collection destination) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: m1 */
    public static List m150989m1(Object[] objArr, int i3) {
        Intrinsics.m151744j(objArr, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
        }
        if (i3 == 0) {
            return CollectionsKt.m151042n();
        }
        if (i3 >= objArr.length) {
            return ArraysKt.m151013y1(objArr);
        }
        if (i3 == 1) {
            return CollectionsKt.m151033e(objArr[0]);
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        for (Object obj : objArr) {
            arrayList.add(obj);
            i4++;
            if (i4 == i3) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n0 */
    public static float m150990n0(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: n1 */
    public static final List m150991n1(Object[] objArr, int i3) {
        Intrinsics.m151744j(objArr, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
        }
        if (i3 == 0) {
            return CollectionsKt.m151042n();
        }
        int length = objArr.length;
        if (i3 >= length) {
            return ArraysKt.m151013y1(objArr);
        }
        if (i3 == 1) {
            return CollectionsKt.m151033e(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = length - i3; i4 < length; i4++) {
            arrayList.add(objArr[i4]);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o0 */
    public static int m150992o0(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: o1 */
    public static final Collection m150993o1(int[] iArr, Collection destination) {
        Intrinsics.m151744j(iArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        for (int i3 : iArr) {
            destination.add(Integer.valueOf(i3));
        }
        return destination;
    }

    /* JADX INFO: renamed from: p0 */
    public static Object m150994p0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: p1 */
    public static Collection m150995p1(Object[] objArr, Collection destination) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        for (Object obj : objArr) {
            destination.add(obj);
        }
        return destination;
    }

    /* JADX INFO: renamed from: q0 */
    public static Object m150996q0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    /* JADX INFO: renamed from: q1 */
    public static HashSet m150997q1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        return (HashSet) m150993o1(iArr, new HashSet(MapsKt.m151195f(iArr.length)));
    }

    /* JADX INFO: renamed from: r0 */
    public static IntRange m150998r0(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        return new IntRange(0, ArraysKt.m151004u0(iArr));
    }

    /* JADX INFO: renamed from: r1 */
    public static HashSet m150999r1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return (HashSet) ArraysKt.m150995p1(objArr, new HashSet(MapsKt.m151195f(objArr.length)));
    }

    /* JADX INFO: renamed from: s0 */
    public static IntRange m151000s0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return new IntRange(0, ArraysKt.m151008w0(objArr));
    }

    /* JADX INFO: renamed from: s1 */
    public static List m151001s1(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? m150925B1(bArr) : CollectionsKt.m151033e(Byte.valueOf(bArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: t0 */
    public static int m151002t0(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        return fArr.length - 1;
    }

    /* JADX INFO: renamed from: t1 */
    public static List m151003t1(char[] cArr) {
        Intrinsics.m151744j(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? m150927C1(cArr) : CollectionsKt.m151033e(Character.valueOf(cArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: u0 */
    public static int m151004u0(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        return iArr.length - 1;
    }

    /* JADX INFO: renamed from: u1 */
    public static List m151005u1(double[] dArr) {
        Intrinsics.m151744j(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? m150929D1(dArr) : CollectionsKt.m151033e(Double.valueOf(dArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: v0 */
    public static int m151006v0(long[] jArr) {
        Intrinsics.m151744j(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: v1 */
    public static List m151007v1(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? m150931E1(fArr) : CollectionsKt.m151033e(Float.valueOf(fArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: w0 */
    public static int m151008w0(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return objArr.length - 1;
    }

    /* JADX INFO: renamed from: w1 */
    public static List m151009w1(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? ArraysKt.m150933F1(iArr) : CollectionsKt.m151033e(Integer.valueOf(iArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: x0 */
    public static Integer m151010x0(int[] iArr, int i3) {
        Intrinsics.m151744j(iArr, "<this>");
        if (i3 < 0 || i3 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i3]);
    }

    /* JADX INFO: renamed from: x1 */
    public static List m151011x1(long[] jArr) {
        Intrinsics.m151744j(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? m150935G1(jArr) : CollectionsKt.m151033e(Long.valueOf(jArr[0]));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: y0 */
    public static Object m151012y0(Object[] objArr, int i3) {
        Intrinsics.m151744j(objArr, "<this>");
        if (i3 < 0 || i3 >= objArr.length) {
            return null;
        }
        return objArr[i3];
    }

    /* JADX INFO: renamed from: y1 */
    public static List m151013y1(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? ArraysKt.m150937H1(objArr) : CollectionsKt.m151033e(objArr[0]);
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: z0 */
    public static int m151014z0(byte[] bArr, byte b3) {
        Intrinsics.m151744j(bArr, "<this>");
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (b3 == bArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: z1 */
    public static List m151015z1(short[] sArr) {
        Intrinsics.m151744j(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? m150939I1(sArr) : CollectionsKt.m151033e(Short.valueOf(sArr[0]));
        }
        return CollectionsKt.m151042n();
    }
}
