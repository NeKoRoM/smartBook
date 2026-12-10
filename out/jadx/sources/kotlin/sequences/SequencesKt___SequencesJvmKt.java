package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/Sequence;", "Ljava/util/SortedSet;", "m", "(Lkotlin/sequences/Sequence;)Ljava/util/SortedSet;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/sequences/SequencesKt")
@SourceDebugExtension
public class SequencesKt___SequencesJvmKt extends SequencesKt__SequencesKt {
    /* JADX INFO: renamed from: m */
    public static SortedSet m157791m(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        return (SortedSet) SequencesKt___SequencesKt.m157806N(sequence, new TreeSet());
    }
}
