package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m150671d2 = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SlidingWindowKt$windowedSequence$$inlined$Sequence$1 implements Sequence<List<Object>> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Sequence f175591a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f175592b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f175593c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ boolean f175594d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ boolean f175595e;

    @Override // kotlin.sequences.Sequence
    /* JADX INFO: renamed from: iterator */
    public Iterator getF182958a() {
        return SlidingWindowKt.m151253b(this.f175591a.getF182958a(), this.f175592b, this.f175593c, this.f175594d, this.f175595e);
    }
}
