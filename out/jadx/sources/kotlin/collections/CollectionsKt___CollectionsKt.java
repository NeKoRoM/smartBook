package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u000b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0015\u0010\u0013\u001a'\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a*\u0010\u0018\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001a\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001c\u0010\u0010\u001a\u001d\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001d\u0010\u0013\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001e\u0010\u0010\u001a\u001f\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001f\u0010\u0013\u001a'\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b%\u0010\u0010\u001a\u001d\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b&\u0010\u0013\u001a\u001f\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b'\u0010\u0010\u001a\u001f\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b(\u0010\u0013\u001a+\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-\u001a=\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a)\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0001*\u000201*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b2\u00103\u001a=\u00107\u001a\u00028\u0000\"\u0010\b\u0000\u00105*\n\u0012\u0006\b\u0000\u0012\u00028\u000104\"\b\b\u0001\u0010\u0001*\u000201*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00022\u0006\u00106\u001a\u00028\u0000¢\u0006\u0004\b7\u00108\u001a+\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001a+\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b=\u0010+\u001a+\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b>\u0010-\u001a#\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b?\u00103\u001a-\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bA\u00103\u001a?\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010D\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Bj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`C¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010H\u001a\u00020G*\b\u0012\u0004\u0012\u00020\u00040 ¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010L\u001a\u00020K*\b\u0012\u0004\u0012\u00020J0 ¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010P\u001a\u00020O*\b\u0012\u0004\u0012\u00020N0 ¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010T\u001a\u00020S*\b\u0012\u0004\u0012\u00020R0 ¢\u0006\u0004\bT\u0010U\u001a\u0017\u0010W\u001a\u00020V*\b\u0012\u0004\u0012\u00020\u00070 ¢\u0006\u0004\bW\u0010X\u001a\u0017\u0010[\u001a\u00020Z*\b\u0012\u0004\u0012\u00020Y0 ¢\u0006\u0004\b[\u0010\\\u001a7\u0010]\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u00105*\n\u0012\u0006\b\u0000\u0012\u00028\u000004*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00106\u001a\u00028\u0001¢\u0006\u0004\b]\u00108\u001a-\u0010`\u001a\u0012\u0012\u0004\u0012\u00028\u00000^j\b\u0012\u0004\u0012\u00028\u0000`_\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b`\u0010a\u001a#\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bb\u00103\u001a#\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00000c\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bd\u00103\u001a#\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000c\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\be\u0010f\u001a#\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000g\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bh\u0010i\u001aC\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010j*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bl\u00100\u001a)\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000m0\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bn\u0010o\u001a#\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bp\u00103\u001a4\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000g\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\br\u0010s\u001a#\u0010u\u001a\b\u0012\u0004\u0012\u00028\u00000t\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bu\u0010i\u001a4\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000g\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bv\u0010s\u001a7\u0010w\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bw\u0010x\u001a\u001d\u0010y\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\by\u0010z\u001a)\u0010{\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b{\u0010|\u001a\u001b\u0010}\u001a\u0004\u0018\u00010R*\b\u0012\u0004\u0012\u00020R0\u0002H\u0007¢\u0006\u0004\b}\u0010~\u001a+\u0010\u007f\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u007f\u0010|\u001a\u001d\u0010\u0080\u0001\u001a\u0004\u0018\u00010R*\b\u0012\u0004\u0012\u00020R0\u0002H\u0007¢\u0006\u0005\b\u0080\u0001\u0010~\u001a-\u0010\u0081\u0001\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0005\b\u0081\u0001\u0010|\u001a6\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0082\u0001\u001a\u00020\u0007H\u0007¢\u0006\u0005\b\u0083\u0001\u0010+\u001a1\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a8\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a1\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u0085\u0001\u001a1\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a8\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u0088\u0001\u001a8\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001aM\u0010\u0091\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0082\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u008f\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001ag\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010j*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0082\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u008f\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u00042\u0018\u0010k\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0004\u0012\u00028\u00010\u000bH\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001aJ\u0010\u0096\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0095\u00010\u0011\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010j*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0006\b\u0096\u0001\u0010\u0088\u0001\u001a\u008e\u0001\u0010¡\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u000f\b\u0001\u0010\u0099\u0001*\b0\u0097\u0001j\u0003`\u0098\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u009a\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009b\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009b\u00012\n\b\u0002\u0010\u009e\u0001\u001a\u00030\u009b\u00012\t\b\u0002\u0010\u009f\u0001\u001a\u00020\u00072\n\b\u0002\u0010 \u0001\u001a\u00030\u009b\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009b\u0001\u0018\u00010\u000b¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001au\u0010¤\u0001\u001a\u00030£\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009b\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009b\u00012\n\b\u0002\u0010\u009e\u0001\u001a\u00030\u009b\u00012\t\b\u0002\u0010\u009f\u0001\u001a\u00020\u00072\n\b\u0002\u0010 \u0001\u001a\u00030\u009b\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009b\u0001\u0018\u00010\u000b¢\u0006\u0006\b¤\u0001\u0010¥\u0001\u001a'\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¦\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001\u001a\u001d\u0010ª\u0001\u001a\u00030©\u0001*\b\u0012\u0004\u0012\u00020Y0\u0002H\u0007¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a\u001b\u0010¬\u0001\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0005\b¬\u0001\u0010z\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u00ad\u0001"}, m150671d2 = {"Lkotlin/internal/OnlyInputTypes;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "element", "", "j0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", "index", "o0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "p0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "t0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "u0", "(Ljava/util/List;)Ljava/lang/Object;", "v0", "w0", "x0", "(Ljava/util/List;I)Ljava/lang/Object;", "y0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "z0", "(Ljava/util/List;Ljava/lang/Object;)I", "F0", "G0", "H0", "I0", "", "Lkotlin/random/Random;", "random", "V0", "(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;", "X0", "Y0", "Z0", "a1", C13832nb.f102296q, "m0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "n0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "q0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "r0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "s0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "Lkotlin/ranges/IntRange;", "indices", "b1", "(Ljava/util/List;Lkotlin/ranges/IntRange;)Ljava/util/List;", "f1", "g1", "W0", "", "c1", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "d1", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "h1", "(Ljava/util/Collection;)[Z", "", "", "i1", "(Ljava/util/Collection;)[B", "", "", "j1", "(Ljava/util/Collection;)[C", "", "", "l1", "(Ljava/util/Collection;)[F", "", "n1", "(Ljava/util/Collection;)[I", "", "", "p1", "(Ljava/util/Collection;)[J", "k1", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "m1", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "o1", "", "q1", "r1", "(Ljava/util/Collection;)Ljava/util/List;", "", "t1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "J0", "Lkotlin/collections/IndexedValue;", "x1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "l0", "other", "A0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "", "s1", "u1", "f0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "k0", "(Ljava/lang/Iterable;)I", "M0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "L0", "(Ljava/lang/Iterable;)Ljava/lang/Float;", "K0", "O0", "N0", "size", "i0", "Q0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "P0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "S0", "U0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "R0", "T0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "v1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "w1", "(Ljava/lang/Iterable;IIZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lkotlin/Pair;", "y1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "B0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "D0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "g0", "(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;", "", "h0", "(Ljava/lang/Iterable;)D", "e1", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
public class CollectionsKt___CollectionsKt extends CollectionsKt___CollectionsJvmKt {
    /* JADX INFO: renamed from: A0 */
    public static Set m151087A0(Iterable iterable, Iterable other) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(other, "other");
        Set setS1 = CollectionsKt.m151145s1(iterable);
        CollectionsKt__MutableCollectionsKt.m151074S(setS1, other);
        return setS1;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Appendable m151088B0(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        buffer.append(prefix);
        int i4 = 0;
        for (Object obj : iterable) {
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

    /* JADX INFO: renamed from: D0 */
    public static final String m151090D0(Iterable iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        String string = ((StringBuilder) m151088B0(iterable, new StringBuilder(), separator, prefix, postfix, i3, truncated, function1)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ String m151091E0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, Function1 function1, int i4, Object obj) {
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
        return m151090D0(iterable, charSequence, charSequence5, charSequence6, i5, charSequence7, function1);
    }

    /* JADX INFO: renamed from: F0 */
    public static Object m151092F0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            return CollectionsKt.m151093G0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: G0 */
    public static Object m151093G0(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(CollectionsKt.m151044p(list));
    }

    /* JADX INFO: renamed from: H0 */
    public static Object m151094H0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: I0 */
    public static Object m151095I0(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: J0 */
    public static List m151096J0(Iterable iterable, Function1 transform) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(transform, "transform");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public static Comparable m151097K0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: L0 */
    public static Float m151098L0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: M0 */
    public static Comparable m151099M0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: N0 */
    public static Comparable m151100N0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: O0 */
    public static Float m151101O0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: P0 */
    public static List m151102P0(Iterable iterable, Iterable elements) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(elements, "elements");
        Collection collectionH = CollectionsKt.m151063H(elements);
        if (collectionH.isEmpty()) {
            return CollectionsKt.m151137o1(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collectionH.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q0 */
    public static List m151103Q0(Iterable iterable, Object obj) {
        Intrinsics.m151744j(iterable, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        boolean z2 = false;
        for (Object obj2 : iterable) {
            boolean z3 = true;
            if (!z2 && Intrinsics.m151739e(obj2, obj)) {
                z2 = true;
                z3 = false;
            }
            if (z3) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: R0 */
    public static List m151104R0(Iterable iterable, Iterable elements) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(elements, "elements");
        if (iterable instanceof Collection) {
            return CollectionsKt.m151106T0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        CollectionsKt.m151060E(arrayList, iterable);
        CollectionsKt.m151060E(arrayList, elements);
        return arrayList;
    }

    /* JADX INFO: renamed from: S0 */
    public static List m151105S0(Iterable iterable, Object obj) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof Collection) {
            return CollectionsKt.m151107U0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        CollectionsKt.m151060E(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: T0 */
    public static List m151106T0(Collection collection, Iterable elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            CollectionsKt.m151060E(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: U0 */
    public static List m151107U0(Collection collection, Object obj) {
        Intrinsics.m151744j(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: V0 */
    public static Object m151108V0(Collection collection, Random random) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return CollectionsKt.m151136o0(collection, random.mo151841j(collection.size()));
    }

    /* JADX INFO: renamed from: W0 */
    public static List m151109W0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return CollectionsKt.m151137o1(iterable);
        }
        List listM151141q1 = m151141q1(iterable);
        CollectionsKt.m151085d0(listM151141q1);
        return listM151141q1;
    }

    /* JADX INFO: renamed from: X0 */
    public static Object m151110X0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            return CollectionsKt.m151111Y0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* JADX INFO: renamed from: Y0 */
    public static Object m151111Y0(List list) {
        Intrinsics.m151744j(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* JADX INFO: renamed from: Z0 */
    public static Object m151112Z0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    /* JADX INFO: renamed from: a1 */
    public static Object m151113a1(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: b1 */
    public static List m151114b1(List list, IntRange indices) {
        Intrinsics.m151744j(list, "<this>");
        Intrinsics.m151744j(indices, "indices");
        return indices.isEmpty() ? CollectionsKt.m151042n() : CollectionsKt.m151137o1(list.subList(indices.getStart().intValue(), indices.mo27675d().intValue() + 1));
    }

    /* JADX INFO: renamed from: c1 */
    public static List m151115c1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listM151141q1 = m151141q1(iterable);
            CollectionsKt.m151058C(listM151141q1);
            return listM151141q1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return CollectionsKt.m151137o1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        ArraysKt.m150860O((Comparable[]) array);
        return ArraysKt.m150870g(array);
    }

    /* JADX INFO: renamed from: d1 */
    public static List m151116d1(Iterable iterable, Comparator comparator) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listM151141q1 = m151141q1(iterable);
            CollectionsKt.m151059D(listM151141q1, comparator);
            return listM151141q1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return CollectionsKt.m151137o1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        ArraysKt___ArraysJvmKt.m150861P(array, comparator);
        return ArraysKt.m150870g(array);
    }

    /* JADX INFO: renamed from: e1 */
    public static int m151117e1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m151118f0(Iterable iterable, Function1 predicate) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((Boolean) predicate.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public static List m151119f1(Iterable iterable, int i3) {
        Intrinsics.m151744j(iterable, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
        }
        if (i3 == 0) {
            return CollectionsKt.m151042n();
        }
        if (iterable instanceof Collection) {
            if (i3 >= ((Collection) iterable).size()) {
                return CollectionsKt.m151137o1(iterable);
            }
            if (i3 == 1) {
                return CollectionsKt.m151033e(CollectionsKt.m151146t0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i3);
        Iterator it = iterable.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i4++;
            if (i4 == i3) {
                break;
            }
        }
        return CollectionsKt__CollectionsKt.m151049u(arrayList);
    }

    /* JADX INFO: renamed from: g0 */
    public static Sequence m151120g0(final Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return new Sequence<Object>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator */
            public Iterator getF182958a() {
                return iterable.iterator();
            }
        };
    }

    /* JADX INFO: renamed from: g1 */
    public static List m151121g1(List list, int i3) {
        Intrinsics.m151744j(list, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
        }
        if (i3 == 0) {
            return CollectionsKt.m151042n();
        }
        int size = list.size();
        if (i3 >= size) {
            return CollectionsKt.m151137o1(list);
        }
        if (i3 == 1) {
            return CollectionsKt.m151033e(CollectionsKt.m151093G0(list));
        }
        ArrayList arrayList = new ArrayList(i3);
        if (list instanceof RandomAccess) {
            for (int i4 = size - i3; i4 < size; i4++) {
                arrayList.add(list.get(i4));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i3);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public static double m151122h0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dLongValue = 0.0d;
        int i3 = 0;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
            i3++;
            if (i3 < 0) {
                CollectionsKt.m151051w();
            }
        }
        if (i3 == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i3);
    }

    /* JADX INFO: renamed from: h1 */
    public static boolean[] m151123h1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            zArr[i3] = ((Boolean) it.next()).booleanValue();
            i3++;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: i0 */
    public static List m151124i0(Iterable iterable, int i3) {
        Intrinsics.m151744j(iterable, "<this>");
        return m151151v1(iterable, i3, i3, true);
    }

    /* JADX INFO: renamed from: i1 */
    public static byte[] m151125i1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            bArr[i3] = ((Number) it.next()).byteValue();
            i3++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m151126j0(Iterable iterable, Object obj) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return m151156y0(iterable, obj) >= 0;
    }

    /* JADX INFO: renamed from: j1 */
    public static char[] m151127j1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        char[] cArr = new char[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            cArr[i3] = ((Character) it.next()).charValue();
            i3++;
        }
        return cArr;
    }

    /* JADX INFO: renamed from: k0 */
    public static int m151128k0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            it.next();
            i3++;
            if (i3 < 0) {
                CollectionsKt.m151051w();
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: k1 */
    public static Collection m151129k1(Iterable iterable, Collection destination) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(destination, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: l0 */
    public static List m151130l0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return CollectionsKt.m151137o1(CollectionsKt.m151145s1(iterable));
    }

    /* JADX INFO: renamed from: l1 */
    public static float[] m151131l1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr[i3] = ((Number) it.next()).floatValue();
            i3++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: m0 */
    public static List m151132m0(Iterable iterable, int i3) {
        ArrayList arrayList;
        Intrinsics.m151744j(iterable, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
        }
        if (i3 == 0) {
            return CollectionsKt.m151137o1(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i3;
            if (size <= 0) {
                return CollectionsKt.m151042n();
            }
            if (size == 1) {
                return CollectionsKt.m151033e(CollectionsKt.m151092F0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i3 < size2) {
                        arrayList.add(((List) iterable).get(i3));
                        i3++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i3);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i4 = 0;
        for (Object obj : iterable) {
            if (i4 >= i3) {
                arrayList.add(obj);
            } else {
                i4++;
            }
        }
        return CollectionsKt__CollectionsKt.m151049u(arrayList);
    }

    /* JADX INFO: renamed from: m1 */
    public static HashSet m151133m1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return (HashSet) CollectionsKt.m151129k1(iterable, new HashSet(MapsKt.m151195f(CollectionsKt.m151055y(iterable, 12))));
    }

    /* JADX INFO: renamed from: n0 */
    public static List m151134n0(List list, int i3) {
        Intrinsics.m151744j(list, "<this>");
        if (i3 >= 0) {
            return CollectionsKt.m151119f1(list, RangesKt.m151903d(list.size() - i3, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: n1 */
    public static int[] m151135n1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = ((Number) it.next()).intValue();
            i3++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o0 */
    public static Object m151136o0(Iterable iterable, final int i3) {
        Intrinsics.m151744j(iterable, "<this>");
        return iterable instanceof List ? ((List) iterable).get(i3) : m151138p0(iterable, i3, new Function1<Integer, Object>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$elementAt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m151159b(int i4) {
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i3 + '.');
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m151159b(((Number) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: o1 */
    public static List m151137o1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return CollectionsKt__CollectionsKt.m151049u(m151141q1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return CollectionsKt.m151042n();
        }
        if (size != 1) {
            return CollectionsKt.m151143r1(collection);
        }
        return CollectionsKt.m151033e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: p0 */
    public static final Object m151138p0(Iterable iterable, int i3, Function1 defaultValue) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i3 < 0 || i3 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i3)) : list.get(i3);
        }
        if (i3 < 0) {
            return defaultValue.invoke(Integer.valueOf(i3));
        }
        int i4 = 0;
        for (Object obj : iterable) {
            int i5 = i4 + 1;
            if (i3 == i4) {
                return obj;
            }
            i4 = i5;
        }
        return defaultValue.invoke(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: p1 */
    public static long[] m151139p1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            jArr[i3] = ((Number) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: q0 */
    public static List m151140q0(Iterable iterable, Function1 predicate) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q1 */
    public static final List m151141q1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return iterable instanceof Collection ? CollectionsKt.m151143r1((Collection) iterable) : (List) CollectionsKt.m151129k1(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: r0 */
    public static List m151142r0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return (List) m151144s0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: r1 */
    public static List m151143r1(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: s0 */
    public static final Collection m151144s0(Iterable iterable, Collection destination) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(destination, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: s1 */
    public static Set m151145s1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) CollectionsKt.m151129k1(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: t0 */
    public static Object m151146t0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            return CollectionsKt.m151148u0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: t1 */
    public static Set m151147t1(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return SetsKt__SetsKt.m151245h((Set) CollectionsKt.m151129k1(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return SetsKt.m151242e();
        }
        if (size != 1) {
            return (Set) CollectionsKt.m151129k1(iterable, new LinkedHashSet(MapsKt.m151195f(collection.size())));
        }
        return SetsKt.m151241d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: u0 */
    public static Object m151148u0(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: u1 */
    public static Set m151149u1(Iterable iterable, Iterable other) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(other, "other");
        Set setS1 = CollectionsKt.m151145s1(iterable);
        CollectionsKt.m151060E(setS1, other);
        return setS1;
    }

    /* JADX INFO: renamed from: v0 */
    public static Object m151150v0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    public static final List m151151v1(Iterable iterable, int i3, int i4, boolean z2) {
        Intrinsics.m151744j(iterable, "<this>");
        SlidingWindowKt.m151252a(i3, i4);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM151253b = SlidingWindowKt.m151253b(iterable.iterator(), i3, i4, z2, false);
            while (itM151253b.hasNext()) {
                arrayList.add((List) itM151253b.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i4) + (size % i4 == 0 ? 0 : 1));
        int i5 = 0;
        while (i5 >= 0 && i5 < size) {
            int iH = RangesKt.m151907h(i3, size - i5);
            if (iH < i3 && !z2) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iH);
            for (int i6 = 0; i6 < iH; i6++) {
                arrayList3.add(list.get(i6 + i5));
            }
            arrayList2.add(arrayList3);
            i5 += i4;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: w0 */
    public static Object m151152w0(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: w1 */
    public static List m151153w1(Iterable iterable, int i3, int i4, boolean z2, Function1 transform) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(transform, "transform");
        SlidingWindowKt.m151252a(i3, i4);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM151253b = SlidingWindowKt.m151253b(iterable.iterator(), i3, i4, z2, true);
            while (itM151253b.hasNext()) {
                arrayList.add(transform.invoke((List) itM151253b.next()));
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        int i5 = 0;
        ArrayList arrayList2 = new ArrayList((size / i4) + (size % i4 == 0 ? 0 : 1));
        MovingSubList movingSubList = new MovingSubList(list);
        while (i5 >= 0 && i5 < size) {
            int iH = RangesKt.m151907h(i3, size - i5);
            if (!z2 && iH < i3) {
                break;
            }
            movingSubList.m151224a(i5, iH + i5);
            arrayList2.add(transform.invoke(movingSubList));
            i5 += i4;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: x0 */
    public static Object m151154x0(List list, int i3) {
        Intrinsics.m151744j(list, "<this>");
        if (i3 < 0 || i3 >= list.size()) {
            return null;
        }
        return list.get(i3);
    }

    /* JADX INFO: renamed from: x1 */
    public static Iterable m151155x1(final Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return new IndexingIterable(new Function0<Iterator<Object>>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$withIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Iterator invoke() {
                return iterable.iterator();
            }
        });
    }

    /* JADX INFO: renamed from: y0 */
    public static final int m151156y0(Iterable iterable, Object obj) {
        Intrinsics.m151744j(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i3 = 0;
        for (Object obj2 : iterable) {
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            if (Intrinsics.m151739e(obj, obj2)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: y1 */
    public static List m151157y1(Iterable iterable, Iterable other) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m151055y(iterable, 10), CollectionsKt.m151055y(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(TuplesKt.m150704a(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z0 */
    public static int m151158z0(List list, Object obj) {
        Intrinsics.m151744j(list, "<this>");
        return list.indexOf(obj);
    }
}
