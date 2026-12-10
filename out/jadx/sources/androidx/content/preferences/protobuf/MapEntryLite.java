package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes11.dex */
public class MapEntryLite<K, V> {

    /* JADX INFO: renamed from: a */
    private final Metadata f36960a;

    /* JADX INFO: renamed from: b */
    private final Object f36961b;

    /* JADX INFO: renamed from: c */
    private final Object f36962c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MapEntryLite$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C22191 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36963a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36963a = iArr;
            try {
                iArr[WireFormat.FieldType.f37153o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36963a[WireFormat.FieldType.f37156r.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36963a[WireFormat.FieldType.f37152n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class Metadata<K, V> {

        /* JADX INFO: renamed from: a */
        public final WireFormat.FieldType f36964a;

        /* JADX INFO: renamed from: b */
        public final Object f36965b;

        /* JADX INFO: renamed from: c */
        public final WireFormat.FieldType f36966c;

        /* JADX INFO: renamed from: d */
        public final Object f36967d;

        public Metadata(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f36964a = fieldType;
            this.f36965b = obj;
            this.f36966c = fieldType2;
            this.f36967d = obj2;
        }
    }

    private MapEntryLite(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f36960a = new Metadata(fieldType, obj, fieldType2, obj2);
        this.f36961b = obj;
        this.f36962c = obj2;
    }

    /* JADX INFO: renamed from: b */
    static int m29834b(Metadata metadata, Object obj, Object obj2) {
        return FieldSet.m29658d(metadata.f36964a, 1, obj) + FieldSet.m29658d(metadata.f36966c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static MapEntryLite m29835d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new MapEntryLite(fieldType, obj, fieldType2, obj2);
    }

    /* JADX INFO: renamed from: e */
    static void m29836e(CodedOutputStream codedOutputStream, Metadata metadata, Object obj, Object obj2) {
        FieldSet.m29668y(codedOutputStream, metadata.f36964a, 1, obj);
        FieldSet.m29668y(codedOutputStream, metadata.f36966c, 2, obj2);
    }

    /* JADX INFO: renamed from: a */
    public int m29837a(int i3, Object obj, Object obj2) {
        return CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(m29834b(this.f36960a, obj, obj2));
    }

    /* JADX INFO: renamed from: c */
    Metadata m29838c() {
        return this.f36960a;
    }
}
