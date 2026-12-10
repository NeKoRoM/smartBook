package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: loaded from: classes14.dex */
public final class BuiltInsBinaryVersion extends BinaryVersion {

    /* JADX INFO: renamed from: g */
    public static final Companion f178554g = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static final BuiltInsBinaryVersion f178555h = new BuiltInsBinaryVersion(1, 0, 7);

    /* JADX INFO: renamed from: i */
    public static final BuiltInsBinaryVersion f178556i = new BuiltInsBinaryVersion(new int[0]);

    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsBinaryVersion m155368a(InputStream stream) {
            Intrinsics.m151744j(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            IntRange intRange = new IntRange(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).mo2657a();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrN1 = CollectionsKt.m151135n1(arrayList);
            return new BuiltInsBinaryVersion(Arrays.copyOf(iArrN1, iArrN1.length));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuiltInsBinaryVersion(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        Intrinsics.m151744j(numbers, "numbers");
    }

    /* JADX INFO: renamed from: h */
    public boolean m155367h() {
        return m155376f(f178555h);
    }
}
