package androidx.emoji2.text.flatbuffer;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class FlexBuffersBuilder {

    /* JADX INFO: renamed from: a */
    private final ReadWriteBuf f37453a;

    /* JADX INFO: renamed from: androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1 */
    /* JADX INFO: loaded from: classes9.dex */
    class C22881 implements Comparator<Value> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FlexBuffersBuilder f37454b;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Value value, Value value2) {
            byte b3;
            byte b4;
            int i3 = value.f37455a;
            int i4 = value2.f37455a;
            do {
                b3 = this.f37454b.f37453a.get(i3);
                b4 = this.f37454b.f37453a.get(i4);
                if (b3 == 0) {
                    return b3 - b4;
                }
                i3++;
                i4++;
            } while (b3 == b4);
            return b3 - b4;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class Value {

        /* JADX INFO: renamed from: a */
        int f37455a;
    }
}
