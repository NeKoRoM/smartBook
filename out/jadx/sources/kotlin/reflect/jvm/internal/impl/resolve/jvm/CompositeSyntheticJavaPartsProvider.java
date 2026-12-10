package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider {

    /* JADX INFO: renamed from: b */
    private final List f179276b;

    public CompositeSyntheticJavaPartsProvider(List inner) {
        Intrinsics.m151744j(inner, "inner");
        this.f179276b = inner;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: a */
    public void mo156640a(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor, List result) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        Intrinsics.m151744j(result, "result");
        Iterator it = this.f179276b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo156640a(_context_receiver_0, thisDescriptor, result);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: b */
    public void mo156641b(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor, Name name, Collection result) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(result, "result");
        Iterator it = this.f179276b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo156641b(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: c */
    public List mo156642c(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        List list = this.f179276b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo156642c(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: d */
    public List mo156643d(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        List list = this.f179276b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo156643d(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: e */
    public void mo156644e(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor, Name name, Collection result) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(result, "result");
        Iterator it = this.f179276b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo156644e(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: f */
    public void mo156645f(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor, Name name, List result) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(result, "result");
        Iterator it = this.f179276b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo156645f(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* JADX INFO: renamed from: g */
    public List mo156646g(LazyJavaResolverContext _context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m151744j(_context_receiver_0, "_context_receiver_0");
        Intrinsics.m151744j(thisDescriptor, "thisDescriptor");
        List list = this.f179276b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo156646g(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }
}
