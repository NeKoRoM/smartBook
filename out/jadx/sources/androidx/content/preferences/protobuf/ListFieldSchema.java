package androidx.content.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
abstract class ListFieldSchema {

    /* JADX INFO: renamed from: a */
    private static final ListFieldSchema f36950a;

    /* JADX INFO: renamed from: b */
    private static final ListFieldSchema f36951b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class ListFieldSchemaFull extends ListFieldSchema {

        /* JADX INFO: renamed from: c */
        private static final Class f36952c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private ListFieldSchemaFull() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static List m29817f(Object obj, long j3) {
            return (List) UnsafeUtil.m30126F(obj, j3);
        }

        /* JADX INFO: renamed from: g */
        private static List m29818g(Object obj, long j3, int i3) {
            List list;
            List listMutableCopyWithCapacity;
            List listM29817f = m29817f(obj, j3);
            if (listM29817f.isEmpty()) {
                if (listM29817f instanceof LazyStringList) {
                    listMutableCopyWithCapacity = new LazyStringArrayList(i3);
                } else {
                    listMutableCopyWithCapacity = ((listM29817f instanceof PrimitiveNonBoxingCollection) && (listM29817f instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) listM29817f).mutableCopyWithCapacity(i3) : new ArrayList(i3);
                }
                UnsafeUtil.m30142V(obj, j3, listMutableCopyWithCapacity);
                return listMutableCopyWithCapacity;
            }
            if (f36952c.isAssignableFrom(listM29817f.getClass())) {
                ArrayList arrayList = new ArrayList(listM29817f.size() + i3);
                arrayList.addAll(listM29817f);
                UnsafeUtil.m30142V(obj, j3, arrayList);
                list = arrayList;
            } else {
                if (!(listM29817f instanceof UnmodifiableLazyStringList)) {
                    if (!(listM29817f instanceof PrimitiveNonBoxingCollection) || !(listM29817f instanceof Internal.ProtobufList)) {
                        return listM29817f;
                    }
                    Internal.ProtobufList protobufList = (Internal.ProtobufList) listM29817f;
                    if (protobufList.isModifiable()) {
                        return listM29817f;
                    }
                    Internal.ProtobufList protobufListMutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(listM29817f.size() + i3);
                    UnsafeUtil.m30142V(obj, j3, protobufListMutableCopyWithCapacity);
                    return protobufListMutableCopyWithCapacity;
                }
                LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(listM29817f.size() + i3);
                lazyStringArrayList.addAll((UnmodifiableLazyStringList) listM29817f);
                UnsafeUtil.m30142V(obj, j3, lazyStringArrayList);
                list = lazyStringArrayList;
            }
            return list;
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        void mo29814c(Object obj, long j3) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.m30126F(obj, j3);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
            } else {
                if (f36952c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList)) {
                    Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                    if (protobufList.isModifiable()) {
                        protobufList.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            UnsafeUtil.m30142V(obj, j3, objUnmodifiableList);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        void mo29815d(Object obj, Object obj2, long j3) {
            List listM29817f = m29817f(obj2, j3);
            List listM29818g = m29818g(obj, j3, listM29817f.size());
            int size = listM29818g.size();
            int size2 = listM29817f.size();
            if (size > 0 && size2 > 0) {
                listM29818g.addAll(listM29817f);
            }
            if (size > 0) {
                listM29817f = listM29818g;
            }
            UnsafeUtil.m30142V(obj, j3, listM29817f);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        List mo29816e(Object obj, long j3) {
            return m29818g(obj, j3, 10);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static Internal.ProtobufList m29819f(Object obj, long j3) {
            return (Internal.ProtobufList) UnsafeUtil.m30126F(obj, j3);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        void mo29814c(Object obj, long j3) {
            m29819f(obj, j3).makeImmutable();
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        void mo29815d(Object obj, Object obj2, long j3) {
            Internal.ProtobufList protobufListM29819f = m29819f(obj, j3);
            Internal.ProtobufList protobufListM29819f2 = m29819f(obj2, j3);
            int size = protobufListM29819f.size();
            int size2 = protobufListM29819f2.size();
            if (size > 0 && size2 > 0) {
                if (!protobufListM29819f.isModifiable()) {
                    protobufListM29819f = protobufListM29819f.mutableCopyWithCapacity(size2 + size);
                }
                protobufListM29819f.addAll(protobufListM29819f2);
            }
            if (size > 0) {
                protobufListM29819f2 = protobufListM29819f;
            }
            UnsafeUtil.m30142V(obj, j3, protobufListM29819f2);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        List mo29816e(Object obj, long j3) {
            Internal.ProtobufList protobufListM29819f = m29819f(obj, j3);
            if (protobufListM29819f.isModifiable()) {
                return protobufListM29819f;
            }
            int size = protobufListM29819f.size();
            Internal.ProtobufList protobufListMutableCopyWithCapacity = protobufListM29819f.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            UnsafeUtil.m30142V(obj, j3, protobufListMutableCopyWithCapacity);
            return protobufListMutableCopyWithCapacity;
        }
    }

    static {
        f36950a = new ListFieldSchemaFull();
        f36951b = new ListFieldSchemaLite();
    }

    private ListFieldSchema() {
    }

    /* JADX INFO: renamed from: a */
    static ListFieldSchema m29812a() {
        return f36950a;
    }

    /* JADX INFO: renamed from: b */
    static ListFieldSchema m29813b() {
        return f36951b;
    }

    /* JADX INFO: renamed from: c */
    abstract void mo29814c(Object obj, long j3);

    /* JADX INFO: renamed from: d */
    abstract void mo29815d(Object obj, Object obj2, long j3);

    /* JADX INFO: renamed from: e */
    abstract List mo29816e(Object obj, long j3);
}
