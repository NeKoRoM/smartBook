package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@CheckReturnValue
abstract class ListFieldSchema {

    /* JADX INFO: renamed from: a */
    private static final ListFieldSchema f93872a;

    /* JADX INFO: renamed from: b */
    private static final ListFieldSchema f93873b;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class ListFieldSchemaFull extends ListFieldSchema {

        /* JADX INFO: renamed from: c */
        private static final Class f93874c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private ListFieldSchemaFull() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static List m88440f(Object obj, long j3) {
            return (List) UnsafeUtil.m88726H(obj, j3);
        }

        /* JADX INFO: renamed from: g */
        private static List m88441g(Object obj, long j3, int i3) {
            List list;
            List listMutableCopyWithCapacity2;
            List listM88440f = m88440f(obj, j3);
            if (listM88440f.isEmpty()) {
                if (listM88440f instanceof LazyStringList) {
                    listMutableCopyWithCapacity2 = new LazyStringArrayList(i3);
                } else {
                    listMutableCopyWithCapacity2 = ((listM88440f instanceof PrimitiveNonBoxingCollection) && (listM88440f instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) listM88440f).mutableCopyWithCapacity2(i3) : new ArrayList(i3);
                }
                UnsafeUtil.m88743Y(obj, j3, listMutableCopyWithCapacity2);
                return listMutableCopyWithCapacity2;
            }
            if (f93874c.isAssignableFrom(listM88440f.getClass())) {
                ArrayList arrayList = new ArrayList(listM88440f.size() + i3);
                arrayList.addAll(listM88440f);
                UnsafeUtil.m88743Y(obj, j3, arrayList);
                list = arrayList;
            } else {
                if (!(listM88440f instanceof UnmodifiableLazyStringList)) {
                    if (!(listM88440f instanceof PrimitiveNonBoxingCollection) || !(listM88440f instanceof Internal.ProtobufList)) {
                        return listM88440f;
                    }
                    Internal.ProtobufList protobufList = (Internal.ProtobufList) listM88440f;
                    if (protobufList.isModifiable()) {
                        return listM88440f;
                    }
                    Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(listM88440f.size() + i3);
                    UnsafeUtil.m88743Y(obj, j3, protobufListMutableCopyWithCapacity2);
                    return protobufListMutableCopyWithCapacity2;
                }
                LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(listM88440f.size() + i3);
                lazyStringArrayList.addAll((UnmodifiableLazyStringList) listM88440f);
                UnsafeUtil.m88743Y(obj, j3, lazyStringArrayList);
                list = lazyStringArrayList;
            }
            return list;
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        void mo88437c(Object obj, long j3) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.m88726H(obj, j3);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
            } else {
                if (f93874c.isAssignableFrom(list.getClass())) {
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
            UnsafeUtil.m88743Y(obj, j3, objUnmodifiableList);
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        void mo88438d(Object obj, Object obj2, long j3) {
            List listM88440f = m88440f(obj2, j3);
            List listM88441g = m88441g(obj, j3, listM88440f.size());
            int size = listM88441g.size();
            int size2 = listM88440f.size();
            if (size > 0 && size2 > 0) {
                listM88441g.addAll(listM88440f);
            }
            if (size > 0) {
                listM88440f = listM88441g;
            }
            UnsafeUtil.m88743Y(obj, j3, listM88440f);
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        List mo88439e(Object obj, long j3) {
            return m88441g(obj, j3, 10);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static Internal.ProtobufList m88442f(Object obj, long j3) {
            return (Internal.ProtobufList) UnsafeUtil.m88726H(obj, j3);
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        void mo88437c(Object obj, long j3) {
            m88442f(obj, j3).makeImmutable();
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        void mo88438d(Object obj, Object obj2, long j3) {
            Internal.ProtobufList protobufListM88442f = m88442f(obj, j3);
            Internal.ProtobufList protobufListM88442f2 = m88442f(obj2, j3);
            int size = protobufListM88442f.size();
            int size2 = protobufListM88442f2.size();
            if (size > 0 && size2 > 0) {
                if (!protobufListM88442f.isModifiable()) {
                    protobufListM88442f = protobufListM88442f.mutableCopyWithCapacity2(size2 + size);
                }
                protobufListM88442f.addAll(protobufListM88442f2);
            }
            if (size > 0) {
                protobufListM88442f2 = protobufListM88442f;
            }
            UnsafeUtil.m88743Y(obj, j3, protobufListM88442f2);
        }

        @Override // com.google.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        List mo88439e(Object obj, long j3) {
            Internal.ProtobufList protobufListM88442f = m88442f(obj, j3);
            if (protobufListM88442f.isModifiable()) {
                return protobufListM88442f;
            }
            int size = protobufListM88442f.size();
            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufListM88442f.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            UnsafeUtil.m88743Y(obj, j3, protobufListMutableCopyWithCapacity2);
            return protobufListMutableCopyWithCapacity2;
        }
    }

    static {
        f93872a = new ListFieldSchemaFull();
        f93873b = new ListFieldSchemaLite();
    }

    private ListFieldSchema() {
    }

    /* JADX INFO: renamed from: a */
    static ListFieldSchema m88435a() {
        return f93872a;
    }

    /* JADX INFO: renamed from: b */
    static ListFieldSchema m88436b() {
        return f93873b;
    }

    /* JADX INFO: renamed from: c */
    abstract void mo88437c(Object obj, long j3);

    /* JADX INFO: renamed from: d */
    abstract void mo88438d(Object obj, Object obj2, long j3);

    /* JADX INFO: renamed from: e */
    abstract List mo88439e(Object obj, long j3);
}
